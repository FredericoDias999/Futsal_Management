package pt.ul.fc.di.css.javafxexample.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;

public class CriarUtilizadorController {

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

    @FXML
    public void initialize() {
        // Cria ToggleGroup e associa aos RadioButtons
        tipoGroup = new ToggleGroup();
        rbJogador.setToggleGroup(tipoGroup);
        rbArbitro.setToggleGroup(tipoGroup);

        // Por padrão, esconde os campos específicos
        atualizarCamposEspecificos();

        // Escuta mudanças na seleção para atualizar UI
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
                JogadorDto jogador = new JogadorDto();
                jogador.setNome(nome);
                jogador.setPosition(isGk);

                boolean sucesso = ApiClient.createJogador(jogador);
                if (!sucesso) {
                    mostrarErro("Erro ao criar Jogador.");
                    return;
                }
            } else if (rbArbitro.isSelected()) {
                boolean certificado = chkCertificado.isSelected();
                ArbitroDto arbitro = new ArbitroDto();
                arbitro.setNome(nome);
                arbitro.setCertificado(certificado);

                boolean sucesso = ApiClient.createArbitro(arbitro);
                if (!sucesso) {
                    mostrarErro("Erro ao criar Árbitro.");
                    return;
                }
            }

            fecharJanela();

        } catch (Exception e) {
            mostrarErro("Erro ao criar utilizador: " + e.getMessage());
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
