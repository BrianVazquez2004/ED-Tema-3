module com.briansystems.listatareapendiente {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.listatareapendiente to javafx.fxml;
    exports com.briansystems.listatareapendiente;
    exports com.briansystems.listatareapendiente.app;
    opens com.briansystems.listatareapendiente.app to javafx.fxml;
}