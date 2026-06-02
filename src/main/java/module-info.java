module com.example.swiftdeliver {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;

    opens com.example.swiftdeliver.classes to javafx.base;
    opens com.example.swiftdeliver.controller to javafx.fxml;
    exports com.example.swiftdeliver;
    opens com.example.swiftdeliver.utils to javafx.base;
}