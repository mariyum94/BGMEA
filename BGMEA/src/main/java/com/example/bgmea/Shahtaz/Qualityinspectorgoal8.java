package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class Qualityinspectorgoal8 {

    @FXML
    private TextField batchIdField;

    @FXML
    private TableColumn<?, ?> colDate;

    @FXML
    private TableColumn<?, ?> colInspector;

    @FXML
    private TableColumn<?, ?> colRemarks;

    @FXML
    private TableColumn<?, ?> colResult;

    @FXML
    private TableView<?> historyTable;

    @FXML
    private Label msglabel;
    @javafx.fxml.FXML
    public void initialize() {
    }

    @FXML
    void ReturnHomeBtn(ActionEvent actionEvent) throws IOException {

        try {
            Scene scene = ((Button) actionEvent.getSource()).getScene();
            Stage stage = (Stage) scene.getWindow();

            FXMLLoader scene2FxmlLoader = new FXMLLoader(QualityinspectorDashboard.class.getResource("/com/example/bgmea/Shahtaz/QualityinspectorDashboard.fxml"));
            Scene scene2 = new Scene(scene2FxmlLoader.load());
            stage.setScene(scene2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }}

    @FXML
    void SearchHistory(ActionEvent event) {

    }

}
