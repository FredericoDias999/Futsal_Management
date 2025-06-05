package pt.ul.fc.di.css.javafxexample.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;

public class CriarEquipaController {

    @FXML
    private TextField nomeTextField;

    @FXML
    private void handleCriarEquipa() {
        String nome = nomeTextField.getText().trim();

        if (nome.isEmpty()) {
            mostrarErro("O nome da equipa não pode estar vazio.");
            return;
        }

        try {
            EquipaDto novaEquipa = new EquipaDto();
            novaEquipa.setNome(nome);
            novaEquipa.setJogadores(new java.util.ArrayList<>());

            boolean criada = ApiClient.createEquipa(novaEquipa);
            
            if (criada) {
                fecharJanela();
            } else {
                mostrarErro("Erro ao criar equipa no servidor.");
            }
        } catch (Exception e) {
            mostrarErro("Erro ao criar equipa: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage stage = (Stage) nomeTextField.getScene().getWindow();
        stage.close();
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
