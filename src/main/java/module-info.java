module org.example.autumnsdp2week2javafxexample {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.autumnsdp2week2javafxexample to javafx.fxml;
    exports org.example.autumnsdp2week2javafxexample;
}