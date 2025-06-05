package pt.ul.fc.di.css.javafxexample.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.CampeonatoPontosDto;

public class CriarCampeonatoPontosController {

    @FXML
    private TextField nomeField;

    @FXML
    private Button salvarButton;

    @FXML
    private Button cancelarButton;

    @FXML
    private void handleSalvar() {
        String nome = nomeField.getText().trim();

        if (nome.isEmpty()) {
            mostrarErro("O nome do campeonato é obrigatório.");
            return;
        }

        CampeonatoPontosDto novoCampeonato = new CampeonatoPontosDto();
        novoCampeonato.setNome(nome);
        novoCampeonato.setPontuacoes(new java.util.ArrayList<>());
        novoCampeonato.setEquipasIds(new java.util.ArrayList<>());
        novoCampeonato.setJogosIds(new java.util.ArrayList<>());
        novoCampeonato.setConquistasIds(new java.util.ArrayList<>());

        try {
            ApiClient.createCampeonatoPontos(novoCampeonato);
            fecharJanela();
        } catch (Exception e) {
            mostrarErro("Erro ao criar campeonato: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage stage = (Stage) nomeField.getScene().getWindow();
        stage.close();
    }

    private void mostrarErro(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
