package pt.ul.fc.di.css.javafxexample.controller;

import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.CampeonatoPontosDto;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;
import pt.ul.fc.di.css.javafxexample.dto.JogoDto;
import pt.ul.fc.di.css.javafxexample.dto.PontuacaoDto;

public class EditarCampeonatoPontosController {

    @FXML private TextField nomeField;
    @FXML private ListView<EquipaDto> listaEquipas;
    @FXML private ListView<JogoDto> listaJogos;
    @FXML private ListView<PontuacaoDto> listaPontuacoes;
    @FXML private Button salvarButton;
    @FXML private Button cancelarButton;

    private CampeonatoPontosDto campeonato;

    private List<EquipaDto> todasEquipas;
    private List<JogoDto> todosJogos;

    public void setCampeonato(CampeonatoPontosDto campeonato) {
        this.campeonato = campeonato;
        nomeField.setText(campeonato.getNome());

        try {
            todasEquipas = ApiClient.getAllEquipas();
            todosJogos = ApiClient.getAllJogos();

            List<EquipaDto> equipasSelecionadas = new ArrayList<>();
            for (Long id : campeonato.getEquipasIds()) {
                todasEquipas.stream().filter(e -> e.getId().equals(id)).findFirst().ifPresent(equipasSelecionadas::add);
            }

            List<JogoDto> jogosSelecionados = new ArrayList<>();
            for (Long id : campeonato.getJogosIds()) {
                todosJogos.stream().filter(j -> j.getId().equals(id)).findFirst().ifPresent(jogosSelecionados::add);
            }

            listaEquipas.setItems(FXCollections.observableArrayList(equipasSelecionadas));
            listaJogos.setItems(FXCollections.observableArrayList(jogosSelecionados));
            listaPontuacoes.setItems(FXCollections.observableArrayList(campeonato.getPontuacoes()));

        } catch (Exception e) {
            mostrarErro("Erro ao carregar dados: " + e.getMessage());
        }
    }

    @FXML
    private void handleSalvar() {
        campeonato.setNome(nomeField.getText().trim());

        List<Long> novaListaEquipas = listaEquipas.getItems().stream().map(EquipaDto::getId).toList();
        List<Long> novaListaJogos = listaJogos.getItems().stream().map(JogoDto::getId).toList();

        campeonato.setEquipasIds(novaListaEquipas);
        campeonato.setJogosIds(novaListaJogos);
        campeonato.setPontuacoes(new ArrayList<>(listaPontuacoes.getItems()));

        try {
            ApiClient.updateCampeonatoPontos(this.campeonato.getId(), campeonato);
            fecharJanela();
        } catch (Exception e) {
            mostrarErro("Erro ao atualizar campeonato: " + e.getMessage());
        }
    }

    @FXML
    private void handleAdicionarEquipa() {
        ChoiceDialog<EquipaDto> dialog = new ChoiceDialog<>(null, todasEquipas);
        dialog.setTitle("Adicionar Equipa");
        dialog.setHeaderText("Escolha uma equipa para adicionar:");

        dialog.showAndWait().ifPresent(e -> {
            if (!listaEquipas.getItems().contains(e)) {
                listaEquipas.getItems().add(e);
                listaPontuacoes.getItems().add(new PontuacaoDto(e.getId(), 0));
            }
        });
    }

    @FXML
    private void handleRemoverEquipa() {
        EquipaDto selecionada = listaEquipas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            listaEquipas.getItems().remove(selecionada);
            listaPontuacoes.getItems().removeIf(p -> p.getEquipaId().equals(selecionada.getId()));
        }
    }

    @FXML
    private void handleAdicionarJogo() {
        ChoiceDialog<JogoDto> dialog = new ChoiceDialog<>(null, todosJogos);
        dialog.setTitle("Adicionar Jogo");
        dialog.setHeaderText("Escolha um jogo para adicionar:");

        dialog.showAndWait().ifPresent(j -> {
            if (!listaJogos.getItems().contains(j)) {
                listaJogos.getItems().add(j);
            }
        });
    }

    @FXML
    private void handleRemoverJogo() {
        JogoDto selecionado = listaJogos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            listaJogos.getItems().remove(selecionado);
        }
    }

    @FXML
    private void handleEditarPontuacao() {
        PontuacaoDto selecionada = listaPontuacoes.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            TextInputDialog dialog = new TextInputDialog(selecionada.getPontos().toString());
            dialog.setTitle("Editar Pontuação");
            dialog.setHeaderText("Nova pontuação para equipa ID: " + selecionada.getEquipaId());

            dialog.showAndWait().ifPresent(pontos -> {
                try {
                    selecionada.setPontos(Integer.parseInt(pontos));
                    listaPontuacoes.refresh();
                } catch (NumberFormatException e) {
                    mostrarErro("Pontuação inválida.");
                }
            });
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

    private void mostrarErro(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
