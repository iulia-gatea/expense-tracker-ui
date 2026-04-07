module ExpenseTrackerUI.main {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires java.net.http;
    requires static lombok;
    requires MaterialFX;
    requires java.prefs;
    requires java.security.sasl;


    opens org.example.expensetrackerui to javafx.fxml;
    opens org.example.expensetrackerui.controller to javafx.fxml;
    opens org.example.expensetrackerui.model to com.google.gson, javafx.base;

    exports org.example.expensetrackerui;
}