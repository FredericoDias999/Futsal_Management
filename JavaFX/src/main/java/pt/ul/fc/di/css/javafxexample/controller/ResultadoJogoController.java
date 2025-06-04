package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.models.ResultadoJogo;

public class ResultadoJogoController implements Initializable {

    @FXML
    private ComboBox<ResultadoJogo> resultadoComboBox;

    private Long jogoId;

    public void setJogoId(Long id) {
        this.jogoId = id;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        resultadoComboBox.getItems().setAll(ResultadoJogo.values());
    }

    @FXML
    public void handleSubmeterResultado(ActionEvent event) {
        ResultadoJogo resultado = resultadoComboBox.getValue();
        if (resultado == null || jogoId == null) {
            mostrarAlerta("Erro", "Por favor selecione um resultado.");
            return;
        }

        try {
            ApiClient.submeterResultado(jogoId, resultado);
            mostrarAlerta("Sucesso", "Resultado registado com sucesso.");
            carregarFXML("/pt/ul/fc/di/css/javafxexample/view/jogo.fxml", event);
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao registar resultado: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    public void voltar(ActionEvent event) {
        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/jogo.fxml", event);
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
