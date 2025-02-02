module de.hsos.ooad.projektmanagement {
    requires javafx.controls;
    requires javafx.fxml;

    opens views to javafx.fxml;
    opens styles to javafx.fxml;
    exports de.hsos.ooad.projektmanagement.viewController;
    opens de.hsos.ooad.projektmanagement.viewController to javafx.fxml;
    exports de.hsos.ooad.projektmanagement.app;
    opens de.hsos.ooad.projektmanagement.app to javafx.fxml;
    exports de.hsos.ooad.projektmanagement.manager;
    exports de.hsos.ooad.projektmanagement.model;
}
