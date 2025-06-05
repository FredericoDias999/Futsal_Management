package pt.ul.fc.di.css.javafxexample.controller;

import java.util.List;
import java.util.stream.Collectors;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.CampeonatoPontosDto;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;
import pt.ul.fc.di.css.javafxexample.dto.PontuacaoDto;

public class CriarCampeonatoPontosController {

    @FXML
    private TextField nomeField;

    @FXML
    private Button salvarButton;

    @FXML
    private Button cancelarButton;

    @FXML
    private ListView<EquipaDto> listaEquipasListView; // Supõe que tens uma DTO de equipa

    @FXML
    private void initialize() {
        carregarEquipas();
    }

    private void carregarEquipas() {
        try {
            List<EquipaDto> equipas = ApiClient.getAllEquipas(); // implementar este método
            listaEquipasListView.getItems().setAll(equipas);
            listaEquipasListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        } catch (Exception e) {
            mostrarErro("Erro ao carregar equipas: " + e.getMessage());
        }
    }

    @FXML
    private void handleSalvar() {
        String nome = nomeField.getText().trim();
        List<EquipaDto> selecionadas = listaEquipasListView.getSelectionModel().getSelectedItems();

        if (nome.isEmpty()) {
            mostrarErro("O nome do campeonato é obrigatório.");
            return;
        }

        if (selecionadas.size() < 8) {
            mostrarErro("Selecione pelo menos 8 equipas.");
            return;
        }

        List<Long> idsEquipas = selecionadas.stream()
            .map(EquipaDto::getId)
            .collect(Collectors.toList());

        CampeonatoPontosDto novoCampeonato = new CampeonatoPontosDto();
        novoCampeonato.setNome(nome);
        novoCampeonato.setEquipasIds(idsEquipas);
        
        for(EquipaDto equipa : selecionadas){
            novoCampeonato.getPontuacoes().add(new PontuacaoDto(equipa.getId(),equipa.getNome(), 0));
        }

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
