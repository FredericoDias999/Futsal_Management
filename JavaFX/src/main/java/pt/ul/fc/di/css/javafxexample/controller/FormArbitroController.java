package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.dto.ArbitroDto;

public class FormArbitroController {

    @FXML
    private TextField nomeField;

    @FXML
    private CheckBox certificadoCheckBox;

    @FXML
    public void handleConfirmar( ActionEvent event) {
        String nome = nomeField.getText();
        boolean certificado = certificadoCheckBox.isSelected();

        if (nome == null || nome.isBlank()) {
            System.out.println("Erro: Nome é obrigatório.");
            return;
        }

        ArbitroDto arbitro = new ArbitroDto();
        arbitro.setNome(nome);
        arbitro.setCertificado(certificado);
        arbitro.setDeleted(false); // assumimos que é novo

        // Aqui podes chamar um serviço ou imprimir
        System.out.println("Árbitro criado:");
        System.out.println("Nome: " + arbitro.getNome());
        System.out.println("Certificado: " + arbitro.isCertificado());

        carregarFXML("/pt/ul/fc/di/css/javafxexample/view/login.fxml", event);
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
