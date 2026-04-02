module com.studentmanager.sef_lab5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.studentmanager.sef_lab5 to javafx.fxml;
    exports com.studentmanager.sef_lab5;
}