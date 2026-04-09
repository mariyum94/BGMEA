package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;


public class ProductionManagergoal3 {

    @FXML
    private Label lastDateLabel;

    @FXML
    private ComboBox<String> machineBox;

    @FXML
    private DatePicker nextDatePicker;

    @FXML
    private Label statusLabel;



    @javafx.fxml.FXML
    public void initialize() {
        machineBox.getItems().addAll("Machine 1", "Machine 2", "Machine 3", "Machine 4");
    }

    @FXML
    void ReturnHome(ActionEvent actionEvent) throws IOException {

        try {
            Scene scene = ((Button) actionEvent.getSource()).getScene();
            Stage stage = (Stage) scene.getWindow();

            FXMLLoader scene2FxmlLoader = new FXMLLoader(ProductionManagerDashboard.class.getResource("/com/example/bgmea/Shahtaz/ProductionManagerDashboard.fxml"));
            Scene scene2 = new Scene(scene2FxmlLoader.load());
            stage.setScene(scene2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }}

    @FXML
    void ScheduleBtn(ActionEvent event) {
        String machine = machineBox.getValue();
        LocalDate nextDate = nextDatePicker.getValue();

        if (machine == null || nextDate == null) {
            statusLabel.setText("Select machine and date first!");
            return;
        }

        lastDateLabel.setText("Next date: " + nextDate);
        statusLabel.setText("Scheduled successfully!");
    }


    }

