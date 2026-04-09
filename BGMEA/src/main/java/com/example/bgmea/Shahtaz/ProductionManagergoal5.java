package com.example.bgmea.Shahtaz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class ProductionManagergoal5 {

    @FXML
    private TextField NameTF;

    @FXML
    private ToggleGroup availabilityGroup;

    @FXML
    private TableColumn<ProductionManagerModelclass3, String> colAvailable;

    @FXML
    private TableColumn<ProductionManagerModelclass3, String> colId;

    @FXML
    private TableColumn<ProductionManagerModelclass3, String> colName;

    @FXML
    private TableColumn<ProductionManagerModelclass3, String> colSkill;

    @FXML
    private ComboBox<String> departmentBox;

    @FXML
    private TextField idTF;

    @FXML
    private ToggleGroup shiftGroup;

    @FXML
    private Label statusLabel;

    @FXML
    private TableView<ProductionManagerModelclass3> workerTable;

    static ArrayList<ProductionManagerModelclass3> list = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSkill.setCellValueFactory(new PropertyValueFactory<>("skill"));
        colAvailable.setCellValueFactory(new PropertyValueFactory<>("availability"));
        workerTable.getItems().addAll(list);

        departmentBox.getItems().addAll("Sewing", "Cutting", "Finishing", "Packing");}

    @FXML
    void AssignShiftBtn(ActionEvent event) {
        ProductionManagerModelclass3 selected =
                workerTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            statusLabel.setText("Select worker first!");
            return;
        }

        RadioButton selectedShift =
                (RadioButton) shiftGroup.getSelectedToggle();

        if (selectedShift == null) {
            statusLabel.setText("Select shift!");
            return;
        }

        statusLabel.setText("Shift assigned: " + selectedShift.getText());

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

    @FXML
    void saveBtn(ActionEvent event) {
        String id = idTF.getText();
        String name = NameTF.getText();
        String skill = departmentBox.getValue();

        RadioButton selectedAvailability =
                (RadioButton) availabilityGroup.getSelectedToggle();

        if (id.isEmpty() || name.isEmpty() || skill == null || selectedAvailability == null) {
            statusLabel.setText("Fill all fields!");
            return;
        }

        String availability = selectedAvailability.getText();

        ProductionManagerModelclass3 worker =
                new ProductionManagerModelclass3(id, name, skill, availability);

        list.add(worker);

        workerTable.getItems().add(worker);

        statusLabel.setText("Worker added!");

        idTF.clear();
        NameTF.clear();
        departmentBox.setValue(null);
        availabilityGroup.selectToggle(null);
    }

    }

