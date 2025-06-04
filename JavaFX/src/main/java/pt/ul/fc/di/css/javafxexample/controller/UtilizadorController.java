package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.UtilizadorDto;

public class UtilizadorController {

    @FXML private Button btnEditar;    // botão para editar (deve estar no seu FXML)
    @FXML private Button btnCancelar;
    @FXML private Button btnEliminar;  // botão para eliminar (deve estar no seu FXML)
    @FXML private GridPane paneJogador;
    @FXML private GridPane paneArbitro;
    @FXML private Label mensagemLabel;
    @FXML private TextField nifField, nomeEdit, nifEdit;
    @FXML private CheckBox checkIsGK;
    @FXML private CheckBox checkCertificado;
    @FXML private GridPane dadosUtilizadorPane;

    private Long utilizadorId;
    private String nomeOriginal;
    private String nifOriginal;
    private boolean isGKOriginal;
    private boolean certificadoOriginal;
    private boolean editando = false;
    private String userType;

    @FXML
    private void handleProcurar() throws Exception {
        String nif = nifField.getText().trim();

        try {
            UtilizadorDto user = ApiClient.getUtilizadorByNif(nif);

            if (user != null) {
                dadosUtilizadorPane.setVisible(true);
                dadosUtilizadorPane.setManaged(true);
                nomeEdit.setText(user.getNome());
                nifEdit.setText(user.getNif());
                utilizadorId = user.getId();

                JogadorDto jogador = ApiClient.getJogadorById(user.getId());
                if (jogador != null) {
                    paneJogador.setVisible(true);
                    paneJogador.setManaged(true);
                    paneArbitro.setVisible(false);
                    paneArbitro.setManaged(false);

                    userType = "jogador";
                    checkIsGK.setSelected(jogador.getPosition());

                } else {
                    ArbitroDto arbitro = ApiClient.getArbitroById(user.getId());
                    if (arbitro != null) {
                        paneJogador.setVisible(false);
                        paneJogador.setManaged(false);
                        paneArbitro.setVisible(true);
                        paneArbitro.setManaged(true);

                        userType = "arbitro";
                        checkCertificado.setSelected(arbitro.isCertificado());
                    }
                }

                // Mostrar os botões para editar e eliminar
                btnEditar.setVisible(true);
                btnEliminar.setVisible(true);

                mensagemLabel.setText("Utilizador encontrado.");
            } else {
                dadosUtilizadorPane.setVisible(false);
                dadosUtilizadorPane.setManaged(false);
                mensagemLabel.setText("Utilizador não encontrado.");

                // Limpar campos e esconder botões
                nomeEdit.clear();
                nifEdit.clear();
                paneJogador.setVisible(false);
                paneJogador.setManaged(false);
                paneArbitro.setVisible(false);
                paneArbitro.setManaged(false);
                btnEditar.setVisible(false);
                btnEliminar.setVisible(false);
            }
        } catch (IOException e) {
            mensagemLabel.setText("Erro na procura: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditar() {
        if (!editando) {
            editando = true;

            nomeOriginal = nomeEdit.getText();
            nifOriginal = nifEdit.getText();
            isGKOriginal = checkIsGK.isSelected();
            certificadoOriginal = checkCertificado.isSelected();

            nomeEdit.setEditable(true);
            nifEdit.setEditable(true);

            checkIsGK.setDisable(false);
            checkCertificado.setDisable(false);

            btnEditar.setText("Guardar");
            btnCancelar.setVisible(true);
        } else {
            // Salvar as alterações (exemplo)
            String nomeNovo = nomeEdit.getText().trim();
            String nifNovo = nifEdit.getText().trim();

            if (nomeNovo.isEmpty() || nifNovo.isEmpty()) {
                mensagemLabel.setText("Nome e NIF não podem estar vazios.");
                return;
            }

            try {
                boolean sucesso = false;
                if (userType.equals("jogador")) {
                    JogadorDto novoJogador = ApiClient.getJogadorById(utilizadorId);
                    novoJogador.setId(utilizadorId);
                    novoJogador.setNome(nomeNovo);
                    novoJogador.setNif(nifNovo);
                    novoJogador.setPosition(checkIsGK.isSelected());
                    sucesso = ApiClient.updateJogador(utilizadorId, novoJogador);
                } else if (userType.equals("arbitro")) {
                    ArbitroDto novoArbitro = ApiClient.getArbitroById(utilizadorId);
                    novoArbitro.setId(utilizadorId);
                    novoArbitro.setNome(nomeNovo);
                    novoArbitro.setNif(nifNovo);
                    novoArbitro.setCertificado(checkCertificado.isSelected());
                    sucesso = ApiClient.updateArbitro(utilizadorId, novoArbitro);
                }

                if (sucesso) {
                    mensagemLabel.setText("Utilizador atualizado com sucesso.");
                    nomeEdit.setEditable(false);
                    nifEdit.setEditable(false);
                    checkIsGK.setDisable(true);
                    checkCertificado.setDisable(true);

                    btnEditar.setText("Editar");
                    btnCancelar.setVisible(false);
                    editando = false;
                } else {
                    mensagemLabel.setText("Falha ao atualizar utilizador.");
                }
            } catch (Exception e) {
                mensagemLabel.setText("Erro ao salvar: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleCancelar() {
        nomeEdit.setText(nomeOriginal);
        nifEdit.setText(nifOriginal);
        checkIsGK.setSelected(isGKOriginal);
        checkCertificado.setSelected(certificadoOriginal);

        nomeEdit.setEditable(false);
        nifEdit.setEditable(false);
        checkIsGK.setDisable(true);
        checkCertificado.setDisable(true);

        btnEditar.setText("Editar");
        btnCancelar.setVisible(false);
        mensagemLabel.setText("");

        editando = false;
    }

    @FXML
    private void handleRemover() {
        if (utilizadorId == null) {
            mensagemLabel.setText("Nenhum utilizador carregado.");
            return;
        }

        try {
            boolean sucesso = false;
            if(userType.equals("jogador")) {
                sucesso = ApiClient.deleteJogador(utilizadorId);
            } else if(userType.equals("arbitro")) {
                sucesso = ApiClient.deleteArbitro(utilizadorId);
            }

            if (sucesso) {
                mensagemLabel.setText("Utilizador removido com sucesso.");
                limparCampos();
            } else {
                mensagemLabel.setText("Utilizador não encontrado ou não pode ser removido.");
            }
        } catch (Exception e) {
            mensagemLabel.setText("Erro ao contactar servidor.");
            e.printStackTrace();
        }
    }

    private void limparCampos() {
        nomeEdit.clear();
        nifEdit.clear();
        checkIsGK.setSelected(false);
        checkCertificado.setSelected(false);
        utilizadorId = null;

        // Esconder painéis específicos e botões para evitar confusão
        paneJogador.setVisible(false);
        paneJogador.setManaged(false);
        paneArbitro.setVisible(false);
        paneArbitro.setManaged(false);

        btnEditar.setVisible(false);
        btnEliminar.setVisible(false);
        btnCancelar.setVisible(false);
    }

    @FXML
    public void voltar(ActionEvent event) {
        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/main_menu.fxml", event);
    }

    private void carregarFXML(String caminho, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
            Scene novaCena = new Scene(loader.load());

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(novaCena);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}