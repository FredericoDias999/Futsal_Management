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
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;

public class EquipaController {

    @FXML
    private ListView<EquipaDto> equipaListView;

    @FXML
    public void initialize() {
        carregarEquipas();
    }

    private void carregarEquipas() {
        try {
            List<EquipaDto> equipas = ApiClient.getAllEquipas();
            equipaListView.getItems().setAll(equipas);
        } catch (Exception e) {
            mostrarErro("Não foi possível carregar as equipas.");
        }
    }

    @FXML
    private void handleCriarEquipa() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/CriarEquipa.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Criar Nova Equipa");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.showAndWait();

            carregarEquipas(); // Atualiza lista após criação
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de criação de equipa: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditarEquipa(MouseEvent event) {
        if (event.getClickCount() == 2) {
            EquipaDto equipaSelecionada = equipaListView.getSelectionModel().getSelectedItem();
            if (equipaSelecionada != null) {
                abrirModalEditarEquipa(equipaSelecionada);
            }
        }
    }

    private void abrirModalEditarEquipa(EquipaDto equipa) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/EditarEquipa.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Editar Equipa");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));

            EditarEquipaController controller = loader.getController();
            controller.setEquipa(equipa);

            stage.showAndWait();
            carregarEquipas(); // Atualiza após edição
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de edição: " + e.getMessage());
        }
    }

    @FXML
    private void handleRemoverEquipa(ActionEvent event) {
        EquipaDto equipaSelecionada = equipaListView.getSelectionModel().getSelectedItem();
        if (equipaSelecionada == null) {
            mostrarErro("Selecione uma equipa para remover.");
            return;
        }

        try {
            boolean sucesso = ApiClient.deleteEquipa(equipaSelecionada.getId());
            if (sucesso) {
                carregarEquipas();
            } else {
                mostrarErro("Não foi possível remover a equipa.");
            }
        } catch (Exception e) {
            mostrarErro("Erro ao remover equipa: " + e.getMessage());
        }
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
