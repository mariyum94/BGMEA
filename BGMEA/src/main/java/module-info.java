module com.example.bgmea {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;



    opens com.example.bgmea to javafx.fxml;
    opens com.example.bgmea.Taiba to javafx.fxml;
    opens com.example.bgmea.Shahtaz to javafx.fxml;

    exports com.example.bgmea;
    exports com.example.bgmea.Taiba;
    exports com.example.bgmea.Shahtaz;
}