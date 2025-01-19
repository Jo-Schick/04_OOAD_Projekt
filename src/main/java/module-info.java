module org.example.projektmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.jfr;


    opens org.example.projektmanagement to javafx.fxml;
    exports org.example.projektmanagement;
}