module com.briansystems.pilaprograma {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.pilaprograma to javafx.fxml;
    exports com.briansystems.pilaprograma;
}