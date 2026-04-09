package com.example.bgmea.Shahtaz;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

import java.util.ArrayList;

public class ProductionManagergoal2 {

    @FXML
    private TableView<ProductionManagerModelclass1> assignmentTable;

    @FXML
    private TableColumn<ProductionManagerModelclass1, String> colLine;

    @FXML
    private TableColumn<ProductionManagerModelclass1, Integer> colWorkers;

    @FXML
    private TableColumn<ProductionManagerModelclass1, String> colStatus;

    @FXML
    private Label msglabel;

    static ArrayList<ProductionManagerModelclass1> list = new ArrayList<>();

    @FXML
    public void initialize() {
        colLine.setCellValueFactory(new PropertyValueFactory<>("line"));
        colWorkers.setCellValueFactory(new PropertyValueFactory<>("workers"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        assignmentTable.getItems().addAll(list);


    }

    @FXML
    void AssignWorkersBtn(ActionEvent event) {
        File f = new File("ProductionPlan.bin");

        FileInputStream fis;
        ObjectInputStream ois;

        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            assignmentTable.getItems().clear();

            while (true) {
                try {
                    ProductionManagerModelclass1 s = (ProductionManagerModelclass1) ois.readObject();
                    assignmentTable.getItems().add(s);
                } catch (EOFException e) {
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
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
