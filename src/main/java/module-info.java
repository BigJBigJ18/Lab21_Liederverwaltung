module com.example.lab21_liederverwaltungv3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.lab21_liederverwaltungv3 to javafx.fxml;
    exports com.example.lab21_liederverwaltungv3;
}