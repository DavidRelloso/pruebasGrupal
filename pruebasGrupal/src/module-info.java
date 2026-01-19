module pruebasGrupal {
    requires javafx.controls;
    requires javafx.fxml;

    exports pruebaJavaFx;
    opens pruebaJavaFx to javafx.graphics, javafx.fxml;
}
