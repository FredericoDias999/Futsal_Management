module pt.ul.fc.di.css.javafxexample {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires transitive javafx.graphics;
    requires com.fasterxml.jackson.databind;
    requires java.net.http;

    opens pt.ul.fc.di.css.javafxexample to javafx.fxml, javafx.web;
    opens pt.ul.fc.di.css.javafxexample.controller to javafx.fxml;
    

    exports pt.ul.fc.di.css.javafxexample;
    exports pt.ul.fc.di.css.javafxexample.dto;
    exports pt.ul.fc.di.css.javafxexample.models;
}
