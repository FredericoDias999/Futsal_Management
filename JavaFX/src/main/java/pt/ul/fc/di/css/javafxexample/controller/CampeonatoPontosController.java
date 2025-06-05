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
import pt.ul.fc.di.css.javafxexample.dto.CampeonatoPontosDto;

public class CampeonatoPontosController {

    @FXML
    private ListView<CampeonatoPontosDto> campeonatoListView;

    @FXML
    public void initialize() {
        carregarCampeonatos();
    }

    private void carregarCampeonatos() {
        try {
            List<CampeonatoPontosDto> campeonatos = ApiClient.getAllCampeonatosPontos();
            campeonatoListView.getItems().setAll(campeonatos);
        } catch (Exception e) {
            mostrarErro("Não foi possível carregar os campeonatos.");
        }
    }

    @FXML
    private void handleCriarCampeonato() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/CriarCampeonatoPontos.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Criar Novo Campeonato");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.showAndWait();

            carregarCampeonatos(); // Atualiza lista após criação
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de criação de campeonato: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditarCampeonato(MouseEvent event) {
        if (event.getClickCount() == 2) {
            CampeonatoPontosDto campeonatoSelecionado = campeonatoListView.getSelectionModel().getSelectedItem();
            if (campeonatoSelecionado != null) {
                abrirModalEditarCampeonato(campeonatoSelecionado);
            }
        }
    }

    private void abrirModalEditarCampeonato(CampeonatoPontosDto campeonato) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/EditarCampeonatoPontos.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Editar Campeonato");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));

            EditarCampeonatoPontosController controller = loader.getController();
            controller.setCampeonato(campeonato);

            stage.showAndWait();
            carregarCampeonatos(); // Atualiza após edição
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de edição: " + e.getMessage());
        }
    }

    @FXML
    private void handleRemoverCampeonato(ActionEvent event) {
        CampeonatoPontosDto campeonatoSelecionado = campeonatoListView.getSelectionModel().getSelectedItem();
        if (campeonatoSelecionado == null) {
            mostrarErro("Selecione um campeonato para remover.");
            return;
        }

        try {
            boolean sucesso = ApiClient.deleteCampeonatoPontos(campeonatoSelecionado.getId());
            if (sucesso) {
                carregarCampeonatos();
            } else {
                mostrarErro("Não foi possível remover o campeonato.");
            }
        } catch (Exception e) {
            mostrarErro("Erro ao remover campeonato: " + e.getMessage());
        }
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

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
