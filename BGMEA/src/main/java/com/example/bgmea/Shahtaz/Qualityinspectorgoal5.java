package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Qualityinspectorgoal5 {

    @FXML
    private Label StatusLabel;

    @FXML
    private TableColumn<QualityinspectorModelclass3, String> colAction;

    @FXML
    private TableColumn<QualityinspectorModelclass3, String> colBatchId;

    @FXML
    private TableColumn<QualityinspectorModelclass3, LocalDate> colDate;

    @FXML
    private TableColumn<QualityinspectorModelclass3, String> colStatus;

    @FXML
    private TextArea reasonArea;

    @FXML
    private TableView<QualityinspectorModelclass3> rejectedTable;
    static ArrayList<QualityinspectorModelclass3> list = new ArrayList<>();
    @FXML
    private TextField cureectiveTF;
    @FXML
    private DatePicker datepicker;
    @FXML
    private TextField batchIdField;

    @javafx.fxml.FXML
    public void initialize() {
        colBatchId.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("action"));

        rejectedTable.getItems().addAll(list);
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
    public void rejectdata(ActionEvent actionEvent) {
        QualityinspectorModelclass3 selected =
                rejectedTable.getSelectionModel().getSelectedItem();

        String id = batchIdField.getText();
        String reason = reasonArea.getText();
        String action = cureectiveTF.getText();
        LocalDate date = datepicker.getValue();

        if (selected == null || id.isEmpty() || reason.isEmpty() || action.isEmpty() || date == null) {
            StatusLabel.setText("Select row + fill all fields!");
            return;
        }

        if (!selected.getBatchId().equals(id)) {
            StatusLabel.setText("Batch ID mismatch!");
            return;
        }

        selected.setStatus("Rejected");
        selected.setAction(action + " | Reason: " + reason);
        selected.setDate(date);

        rejectedTable.refresh();

        StatusLabel.setText("Rejected & Updated!");
    }}