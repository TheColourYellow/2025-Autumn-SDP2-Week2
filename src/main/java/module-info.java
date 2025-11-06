module org.example.autumnsdp2week2javafxexample {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.autumnsdp2week2javafxexample to javafx.fxml;
    exports org.example.autumnsdp2week2javafxexample;
}