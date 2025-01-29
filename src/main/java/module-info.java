module de.hsos.ooad.projektmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.common;

    opens de.hsos.ooad.projektmanagement to javafx.fxml;
    opens views to javafx.fxml;
    opens styles to javafx.fxml;
    exports de.hsos.ooad.projektmanagement;
}
