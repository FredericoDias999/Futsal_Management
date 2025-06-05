package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.UtilizadorDto;


public class UtilizadorController {

    @FXML
    private ListView<UtilizadorDto> utilizadorListView;

    @FXML
    public void initialize() {
        carregarUtilizadores();
    }

    private void carregarUtilizadores() {
        try {
            List<UtilizadorDto> utilizadores = ApiClient.getAllUtilizadores();
            utilizadorListView.getItems().setAll(utilizadores);
        } catch (Exception e) {
           System.out.println("Não há utilizadores para mostrar.");
        }
    }

    @FXML
    private void handleCriarUtilizador() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/CriarUtilizador.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Criar Novo Utilizador");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.showAndWait();

            carregarUtilizadores(); // Atualiza lista após criação
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de criação de utilizador: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditarUtilizador(MouseEvent event) {
        if (event.getClickCount() == 2) {
            UtilizadorDto utilizadorSelecionado = utilizadorListView.getSelectionModel().getSelectedItem();
            if (utilizadorSelecionado != null) {
                abrirModalEditarUtilizador(utilizadorSelecionado);
            }
        }
    }

    private void abrirModalEditarUtilizador(UtilizadorDto utilizador) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/EditarUtilizador.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Editar Utilizador");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));

            EditarUtilizadorController controller = loader.getController();
            controller.setUtilizador(utilizador);

            stage.showAndWait();
            carregarUtilizadores(); // Atualiza após edição
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de edição: " + e.getMessage());
        }
    }

    @FXML
    private void handleRemoverUtilizador(ActionEvent event) {
        UtilizadorDto utilizadorSelecionado = utilizadorListView.getSelectionModel().getSelectedItem();
        if (utilizadorSelecionado == null) {
            mostrarErro("Selecione um utilizador para remover.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar Remoção");
        confirm.setHeaderText(null);
        confirm.setContentText("Tem certeza que deseja remover o utilizador: " + utilizadorSelecionado.getNome() + "?");

        confirm.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                try {
                    boolean sucesso;
                    if(utilizadorSelecionado instanceof JogadorDto){
                        sucesso = ApiClient.deleteJogador(utilizadorSelecionado.getId());
                    } else {
                        sucesso = ApiClient.deleteArbitro(utilizadorSelecionado.getId());
                        
                    }

                    if (sucesso) {
                        carregarUtilizadores();
                    } else {
                        mostrarErro("Não foi possível remover o utilizador.");
                    }
                } catch (Exception e) {
                    mostrarErro("Erro ao remover utilizador: " + e.getMessage());
                }
            }
        });
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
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
