module org.example.tipcalculator {
    // JavaFX modules you use
    requires javafx.base;
    requires javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.tipcalculator to javafx.fxml;

    exports org.example.tipcalculator;
}
