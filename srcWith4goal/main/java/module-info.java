module org.main.btrc_simulating_website_project {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.main.btrc_simulating_website_project to javafx.fxml;
    opens org.main.btrc_simulating_website_project.controller to javafx.fxml;
    opens org.main.btrc_simulating_website_project.model to javafx.base;

    exports org.main.btrc_simulating_website_project;
    exports org.main.btrc_simulating_website_project.controller;
    exports org.main.btrc_simulating_website_project.model;
    exports org.main.btrc_simulating_website_project.service;
}
