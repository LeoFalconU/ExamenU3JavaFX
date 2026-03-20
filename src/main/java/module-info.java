module com.example.examen2b {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.examen2b to javafx.fxml;
    exports com.example.examen2b;
}