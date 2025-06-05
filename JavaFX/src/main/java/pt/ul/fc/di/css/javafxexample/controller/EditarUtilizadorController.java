package pt.ul.fc.di.css.javafxexample.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.UtilizadorDto;

public class EditarUtilizadorController {

    @FXML
    private TextField nomeField;

    @FXML
    private RadioButton rbJogador;

    @FXML
    private RadioButton rbArbitro;

    @FXML
    private CheckBox chkGk;

    @FXML
    private CheckBox chkCertificado;

    private ToggleGroup tipoGroup;

    // Guarda referência ao utilizador que está a editar
    private UtilizadorDto utilizador;

    @FXML
    public void initialize() {
        tipoGroup = new ToggleGroup();
        rbJogador.setToggleGroup(tipoGroup);
        rbArbitro.setToggleGroup(tipoGroup);

        // Atualiza visibilidade dos campos específicos conforme seleção
        tipoGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            atualizarCamposEspecificos();
        });
    }

    private void atualizarCamposEspecificos() {
        boolean isJogador = rbJogador.isSelected();
        boolean isArbitro = rbArbitro.isSelected();

        chkGk.setDisable(!isJogador);
        chkGk.setVisible(isJogador);

        chkCertificado.setDisable(!isArbitro);
        chkCertificado.setVisible(isArbitro);
    }

    // Método público para setar o utilizador que será editado
    public void setUtilizador(UtilizadorDto utilizador) {
        this.utilizador = utilizador;

        nomeField.setText(utilizador.getNome());

        // Preenche campos específicos e seleciona tipo conforme instância
        if (utilizador instanceof JogadorDto) {
            rbJogador.setSelected(true);
            chkGk.setSelected(((JogadorDto) utilizador).getPosition());
        } else if (utilizador instanceof ArbitroDto) {
            rbArbitro.setSelected(true);
            chkCertificado.setSelected(((ArbitroDto) utilizador).isCertificado());
        }

        atualizarCamposEspecificos();
    }

    @FXML
    private void handleSalvar() {
        String nome = nomeField.getText().trim();

        if (nome.isEmpty()) {
            mostrarErro("O nome não pode estar vazio.");
            return;
        }

        if (tipoGroup.getSelectedToggle() == null) {
            mostrarErro("Selecione o tipo de utilizador (Jogador ou Árbitro).");
            return;
        }

        try {
            if (rbJogador.isSelected()) {
                boolean isGk = chkGk.isSelected();
                JogadorDto jogador;

                // Se o utilizador original era jogador, atualiza; se não, cria novo JogadorDto (possível mudança de tipo)
                if (utilizador instanceof JogadorDto) {
                    jogador = (JogadorDto) utilizador;
                } else {
                    jogador = new JogadorDto();
                    jogador.setId(utilizador.getId());
                }

                jogador.setNome(nome);
                jogador.setPosition(isGk);

                boolean sucesso = ApiClient.updateJogador(utilizador.getId(), jogador);
                if (!sucesso) {
                    mostrarErro("Erro ao atualizar Jogador.");
                    return;
                }

            } else if (rbArbitro.isSelected()) {
                boolean certificado = chkCertificado.isSelected();
                ArbitroDto arbitro;

                if (utilizador instanceof ArbitroDto) {
                    arbitro = (ArbitroDto) utilizador;
                } else {
                    arbitro = new ArbitroDto();
                    arbitro.setId(utilizador.getId());
                }

                arbitro.setNome(nome);
                arbitro.setCertificado(certificado);

                boolean sucesso = ApiClient.updateArbitro(utilizador.getId(),arbitro);
                if (!sucesso) {
                    mostrarErro("Erro ao atualizar Árbitro.");
                    return;
                }
            }

            fecharJanela();

        } catch (Exception e) {
            mostrarErro("Erro ao atualizar utilizador: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        fecharJanela();
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    private void fecharJanela() {
        Stage stage = (Stage) nomeField.getScene().getWindow();
        stage.close();
    }
}
