module com.briansystems.ejemplocolas {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    exports com.briansystems.ejemplocolas.app;
    exports com.briansystems.ejemplocolas.modelos;
    opens com.briansystems.ejemplocolas.app to javafx.fxml;
}
