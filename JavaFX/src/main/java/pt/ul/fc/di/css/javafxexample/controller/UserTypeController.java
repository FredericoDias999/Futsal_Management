package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class UserTypeController {

    @FXML
    public void escolherJogador(ActionEvent event) {
        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/form_player.fxml", event);
    }

    @FXML
    public void escolherArbitro(ActionEvent event) {
        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/form_referee.fxml", event);
    }

    @FXML
    public void voltar(ActionEvent event) {
        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/login.fxml", event);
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
