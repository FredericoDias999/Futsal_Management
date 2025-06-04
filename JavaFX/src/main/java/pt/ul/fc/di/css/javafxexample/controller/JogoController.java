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
import pt.ul.fc.di.css.javafxexample.dto.JogoDto;

public class JogoController {

    @FXML
    private ListView<JogoDto> jogoListView;

    @FXML
    public void initialize() {
        carregarJogos();
    }

    private void carregarJogos() {
        try {
            List<JogoDto> jogos = ApiClient.getAllJogos();
            jogoListView.getItems().setAll(jogos);
        } catch (Exception e) {
            System.out.println("Não há jogos para mostrar.");
        }
    }


    @FXML
    private void handleCriarJogo() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/CriarJogo.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Criar Novo Jogo");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            stage.showAndWait();

            carregarJogos(); // Atualiza lista após criação
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de criação de jogo: " + e.getMessage());
        }
    }

    @FXML
    private void handleSelecionarJogo(MouseEvent event) {
        if (event.getClickCount() == 2) {
            JogoDto jogoSelecionado = jogoListView.getSelectionModel().getSelectedItem();
            if (jogoSelecionado != null) {
                abrirModalResultado(jogoSelecionado);
            }
        }
    }

    private void abrirModalResultado(JogoDto jogo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/pt/ul/fc/di/css/javafxexample/view/ResultadoJogo.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Registar Resultado");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));

            ResultadoJogoController controller = loader.getController();
            controller.setJogoId(jogo.getId());

            stage.showAndWait();
            carregarJogos(); // Atualiza após registo de resultado
        } catch (Exception e) {
            mostrarErro("Erro ao abrir janela de resultado: " + e.getMessage());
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
