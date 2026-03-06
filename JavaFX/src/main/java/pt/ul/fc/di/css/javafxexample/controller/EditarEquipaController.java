package pt.ul.fc.di.css.javafxexample.controller;

import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;
import pt.ul.fc.di.css.javafxexample.dto.JogadorDto;
import pt.ul.fc.di.css.javafxexample.dto.TitularDto;

public class EditarEquipaController {

  @FXML private TextField nomeEquipaField;

  @FXML private ListView<JogadorDto> jogadoresDisponiveisList;

  @FXML private ListView<JogadorDto> jogadoresEquipaList;

  @FXML private ListView<JogadorDto> titularesList;

  @FXML private ComboBox<JogadorDto> gkComboBox;

  private EquipaDto equipa;
  private ObservableList<JogadorDto> jogadoresDisponiveis = FXCollections.observableArrayList();
  private ObservableList<JogadorDto> jogadoresEquipa = FXCollections.observableArrayList();
  private ObservableList<JogadorDto> titulares = FXCollections.observableArrayList();

  public void setEquipa(EquipaDto equipa) {
    this.equipa = equipa;
    nomeEquipaField.setText(equipa.getNome());
    jogadoresEquipa.setAll(equipa.getJogadores());
    titulares.setAll(
        equipa.getEquipaInicial() != null
            ? equipa.getEquipaInicial().getJogadores()
            : new ArrayList<>());
    jogadoresEquipaList.setItems(jogadoresEquipa);
    titularesList.setItems(titulares);
    atualizarGkComboBox(); // Atualizar combo para mostrar só titulares

    if (equipa.getEquipaInicial() != null && equipa.getEquipaInicial().getGk() != null) {
      gkComboBox.setValue(equipa.getEquipaInicial().getGk());
    }
  }

  @FXML
  private void initialize() {
    try {
      List<JogadorDto> todosJogadores = ApiClient.getJogadores();
      jogadoresDisponiveis.setAll(todosJogadores);
      jogadoresDisponiveisList.setItems(jogadoresDisponiveis);

      // Inicializar listas vazias
      jogadoresEquipa = FXCollections.observableArrayList();
      titulares = FXCollections.observableArrayList();

      jogadoresEquipaList.setItems(jogadoresEquipa);
      titularesList.setItems(titulares);
      gkComboBox.setItems(titulares); // GK só pode ser titular
    } catch (Exception e) {
      mostrarErro("Erro ao carregar jogadores disponíveis: " + e.getMessage());
    }
  }

  @FXML
  private void handleAdicionarJogador() throws Exception {
    JogadorDto selecionado = jogadoresDisponiveisList.getSelectionModel().getSelectedItem();
    if (selecionado != null && !jogadoresEquipa.contains(selecionado)) {
      boolean adicionado = ApiClient.addJogadorToEquipa(this.equipa.getId(), selecionado.getId());
      if(adicionado) {
        jogadoresEquipa.add(selecionado);
        // Atualiza lista jogadores equipa
        jogadoresEquipaList.setItems(jogadoresEquipa);
      }
    }
  }

  @FXML
  private void handleRemoverJogador() throws Exception {
    JogadorDto selecionado = jogadoresEquipaList.getSelectionModel().getSelectedItem();
    System.out.println(selecionado.getId());
    this.equipa = ApiClient.getEquipa(this.equipa.getId());
    System.out.println("Jogadores Equipa: " + this.equipa.getJogadores());
    System.out.println("Jogadores Equipa: " + this.equipa.getJogadores().get(0).getId());

    if (selecionado != null) {
      boolean removido = ApiClient.removeJogadorFromEquipa(this.equipa.getId(), selecionado.getId());
      if(removido){
        jogadoresEquipa.remove(selecionado);

        // Remove da lista titulares também, se estiver lá
        titulares.remove(selecionado);

        // Se GK for esse jogador, limpa seleção
        if (gkComboBox.getValue() != null && gkComboBox.getValue().equals(selecionado)) {
            gkComboBox.setValue(null);
        }

        atualizarGkComboBox();
      }else{
          System.err.println("Não foi possivel remover jogador");
      } 
    }
  }

  @FXML
  private void handleDefinirTitular() {
    JogadorDto selecionado = jogadoresEquipaList.getSelectionModel().getSelectedItem();
    if (selecionado != null && !titulares.contains(selecionado) && titulares.size() < 4) {
      titulares.add(selecionado);
      atualizarGkComboBox();
    }
  }

  // Novo método para remover titular
  @FXML
  private void handleRemoverTitular() {
    JogadorDto selecionado = titularesList.getSelectionModel().getSelectedItem();
    if (selecionado != null) {
      titulares.remove(selecionado);
      // Se GK for esse jogador, limpa seleção
      if (gkComboBox.getValue() != null && gkComboBox.getValue().equals(selecionado)) {
        gkComboBox.setValue(null);
      }
      atualizarGkComboBox();
    }
  }

  private void atualizarGkComboBox() {
    // GK só pode ser um dos titulares
    gkComboBox.setItems(FXCollections.observableArrayList(titulares));
  }

  @FXML
  private void handleGuardar() {
    if (nomeEquipaField.getText().isBlank()) {
      mostrarErro("O nome da equipa não pode estar vazio.");
      return;
    }

    if (!jogadoresEquipa.isEmpty() && titulares.isEmpty()) {
      mostrarErro("A equipa titular deve ter pelo menos um jogador.");
      return;
    }

    if (gkComboBox.getValue() == null && titulares.size() > 0) {
      mostrarErro("Deve escolher um guarda-redes (GK) entre os titulares.");
      return;
    }

    equipa.setNome(nomeEquipaField.getText());

    TitularDto titularDto = new TitularDto();
    titularDto.setNome(equipa.getNome() + "Titular");
    titularDto.setJogadores(new ArrayList<>(titulares));
    titularDto.setGk(gkComboBox.getValue());
    titularDto.setEquipaId(equipa.getId());

    try {
      ApiClient.addTitular(equipa.getId(), titularDto);
    } catch (Exception e) {
      mostrarErro("Erro ao adicionar titular: " + e.getMessage());
      return;
    }

    try {
      ApiClient.updateEquipa(equipa.getId(), equipa);
      fecharJanela();
    } catch (Exception e) {
      mostrarErro("Erro ao guardar equipa: " + e.getMessage());
    }
  }

  @FXML
  private void handleCancelar() {
    fecharJanela();
  }

  private void fecharJanela() {
    Stage stage = (Stage) nomeEquipaField.getScene().getWindow();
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
