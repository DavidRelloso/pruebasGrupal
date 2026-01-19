module pruebasGrupal {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.desktop;

    exports pruebaJavaFx;
    opens pruebaJavaFx to javafx.graphics, javafx.fxml;
}
