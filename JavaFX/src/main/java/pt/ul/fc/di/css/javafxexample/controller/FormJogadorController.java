package pt.ul.fc.di.css.javafxexample.controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;

public class FormJogadorController {

    @FXML
    private TextField nomeField;

    @FXML
    private CheckBox gkCheckBox;

    @FXML
    public void handleConfirmar(ActionEvent event) {
        String nome = nomeField.getText();
        boolean isGk = gkCheckBox.isSelected();

        if (nome == null || nome.isBlank()) {
            System.out.println("Erro: Nome é obrigatório.");
            return;
        }

        JogadorDto jogador = new JogadorDto();
        jogador.setNome(nome);
        jogador.setPosition(isGk); // setter correto
        jogador.setDeleted(false); // novo utilizador

        // Aqui pode ser enviado para o servidor ou adicionado a uma lista
        System.out.println("Jogador criado:");
        System.out.println("Nome: " + jogador.getNome());
        System.out.println("É guarda-redes? " + jogador.getPosition());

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
