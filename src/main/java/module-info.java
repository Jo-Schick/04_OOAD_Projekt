module org.example.projektmanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.projektmanagement to javafx.fxml;
    exports org.example.projektmanagement;
}