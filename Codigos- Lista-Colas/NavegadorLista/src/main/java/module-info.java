module com.briansystems.navegadorlista {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.navegadorlista to javafx.fxml;
    exports com.briansystems.navegadorlista;
    exports com.briansystems.navegadorlista.app;
    opens com.briansystems.navegadorlista.app to javafx.fxml;
}