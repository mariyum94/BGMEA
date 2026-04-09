package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class ProductionManagergoal7 {

    @FXML
    private DatePicker fromDate;

    @FXML
    private TextArea reportArea;

    @FXML
    private Label statusLabel;

    @FXML
    private DatePicker toDate;
    @javafx.fxml.FXML
    public void initialize() {
    }

    @FXML
    void GenerateReport(ActionEvent event) {
        if (fromDate.getValue() == null || toDate.getValue() == null) {
            statusLabel.setText("Select dates first!");
            return;
        }

        reportArea.setText(
                "Report generated from " + fromDate.getValue() +
                        " to " + toDate.getValue()
        );

        statusLabel.setText("Done!");
    }

    @FXML
    void ReturnHomeBtn(ActionEvent actionEvent) throws IOException {

        try {
            Scene scene = ((Button) actionEvent.getSource()).getScene();
            Stage stage = (Stage) scene.getWindow();

            FXMLLoader scene2FxmlLoader = new FXMLLoader(ProductionManagerDashboard.class.getResource("/com/example/bgmea/Shahtaz/ProductionManagerDashboard.fxml"));
            Scene scene2 = new Scene(scene2FxmlLoader.load());
            stage.setScene(scene2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }}

}
