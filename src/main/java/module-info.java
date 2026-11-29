module org.main.btrc_simulating_website_project {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.main.btrc_simulating_website_project to javafx.fxml;
    // the tables read the getters of these classes (PropertyValueFactory)
    opens org.main.btrc_simulating_website_project.nonuser to javafx.base;

    exports org.main.btrc_simulating_website_project;
    exports org.main.btrc_simulating_website_project.user;
    exports org.main.btrc_simulating_website_project.nonuser;
    exports org.main.btrc_simulating_website_project.utility;
}
