package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ProductionManagergoal8 {

    @FXML
    private TextArea reportArea;

    @FXML
    private Label statusLabel;
    @FXML
    private TextField productionTF;
    @FXML
    private TextField labourTF;
    @FXML
    private TextField efficiencyTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @FXML
    void AnalyzeBtn(ActionEvent event) {
        productionTF.setText("1000");
        labourTF.setText("40");
        efficiencyTF.setText("80%");
        reportArea.setText("Efficiency is 80%");
        statusLabel.setText("Done");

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
