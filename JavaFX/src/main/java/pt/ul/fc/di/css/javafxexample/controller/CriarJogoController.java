package pt.ul.fc.di.css.javafxexample.controller;

import java.time.format.DateTimeFormatter;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import pt.ul.fc.di.css.javafxexample.api.ApiClient;
import pt.ul.fc.di.css.javafxexample.dto.EquipaDto;
import pt.ul.fc.di.css.javafxexample.dto.JogoDto;
import pt.ul.fc.di.css.javafxexample.models.Campo;
import pt.ul.fc.di.css.javafxexample.models.Turno;

public class CriarJogoController {

    @FXML private DatePicker dataJogoPicker;
    @FXML private ComboBox<EquipaDto> equipaCasaComboBox;
    @FXML private ComboBox<EquipaDto> equipaForaComboBox;
    @FXML private ComboBox<Campo> campoComboBox;
    @FXML private ComboBox<Turno> turnoComboBox;
    @FXML private CheckBox amigavelCheckBox;
    @FXML private Label mensagemLabel;

    @FXML
    public void initialize() {
        try {
            List<EquipaDto> equipas = ApiClient.getAllEquipas();
            equipaCasaComboBox.getItems().addAll(equipas);
            equipaForaComboBox.getItems().addAll(equipas);

            campoComboBox.getItems().addAll(Campo.values());
            turnoComboBox.getItems().addAll(Turno.values());

        } catch (Exception e) {
            mensagemLabel.setText("Erro ao carregar dados: " + e.getMessage());
            e.printStackTrace(); // Adiciona isto para ver o erro real
        }
    }


    @FXML
    public void handleCriarJogo(ActionEvent event) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String dataFormatada = dataJogoPicker.getValue().format(formatter);
            System.out.println(dataFormatada);

            EquipaDto casa = equipaCasaComboBox.getValue();
            EquipaDto fora = equipaForaComboBox.getValue();
            Campo campo = campoComboBox.getValue();
            Turno turno = turnoComboBox.getValue();
            boolean amigavel = amigavelCheckBox.isSelected();

            if (dataFormatada == null || casa == null || fora == null || campo == null || turno == null) {
                mensagemLabel.setText("Todos os campos devem ser preenchidos.");
                return;
            }

            JogoDto jogo = new JogoDto();
            jogo.setDate(dataFormatada);
            jogo.setTitularCasa(casa.getEquipaInicial());
            jogo.setTitularFora(fora.getEquipaInicial());
            jogo.setCampo(campo);
            jogo.setTurno(turno);
            jogo.setAmigavel(amigavel);

            boolean success = ApiClient.createJogo(jogo);
            if (success) {
                fecharJanela();
                mensagemLabel.setText("Jogo criado com sucesso!");
            } else {
                mensagemLabel.setText("Erro ao criar jogo no servidor.");
            }
            
        } catch (Exception e) {
            mensagemLabel.setText("Erro ao criar jogo: " + e.getMessage());
        }
    }

    private void fecharJanela() {
        Stage stage = (Stage) mensagemLabel.getScene().getWindow();
        stage.close();
    }

}
