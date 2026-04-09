package com.example.bgmea.Taiba;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class HR6 {

    @FXML
    private ChoiceBox<?> moduleChoiceBox;

    @FXML
    private Label statusLabel;

    @FXML
    private DatePicker trainingDatePicker;
    @javafx.fxml.FXML
    public void initialize() {
    }


    @FXML
    void assignBtn(ActionEvent event) {

    }

    @FXML
    void returnBtn(ActionEvent actionEvent) throws IOException {

        try {
            Scene scene = ((Button) actionEvent.getSource()).getScene();
            Stage stage = (Stage) scene.getWindow();

            FXMLLoader scene2FxmlLoader = new FXMLLoader(HRDashboard.class.getResource("/com/example/bgmea/Taiba/HRDashboard.fxml"));
            Scene scene2 = new Scene(scene2FxmlLoader.load());
            stage.setScene(scene2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }}

}
