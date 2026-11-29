module btrc {
    requires javafx.controls;
    requires javafx.fxml;

    opens btrc to javafx.graphics, javafx.fxml;
    opens btrc.controller to javafx.fxml;
    opens btrc.view to javafx.fxml;

    exports btrc;
    exports btrc.model;
    exports btrc.storage;
    exports btrc.controller;
    exports btrc.view;
}