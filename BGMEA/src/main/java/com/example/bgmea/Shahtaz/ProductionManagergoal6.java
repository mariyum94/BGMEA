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

public class ProductionManagergoal6 {

    @FXML
    private TableView<ProductionManagerModelclass4> batchTable;

    @FXML
    private TableColumn<ProductionManagerModelclass4, String> colBatchId;

    @FXML
    private TableColumn<ProductionManagerModelclass4, String> colProduct;

    @FXML
    private TableColumn<ProductionManagerModelclass4, String> colStatus;

    @FXML
    private Label confirmationLabel;
    static ArrayList<ProductionManagerModelclass4> list = new ArrayList<>();
    @FXML
    private TextField batchTF;
    @FXML
    private TextField producTf;

    @javafx.fxml.FXML
    public void initialize() {
        colBatchId.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        colProduct.setCellValueFactory(new PropertyValueFactory<>("product"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        batchTable.getItems().addAll(list);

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
    public void adddatatoSendRequest(ActionEvent actionEvent) {
        String batchId = batchTF.getText();
        String product = producTf.getText();

        if (batchId.isEmpty() || product.isEmpty()) {
            confirmationLabel.setText("Please enter all fields!");
            return;
        }
        ProductionManagerModelclass4 newData =
                new ProductionManagerModelclass4(batchId, product, "Pending");

        list.add(newData);
        batchTable.getItems().add(newData);

        confirmationLabel.setText("Batch added!");

        batchTF.clear();
        producTf.clear();
    }
    }


