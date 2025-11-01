module estructuradatos.proyectofinal {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.graphics;

    opens estructuradatos.proyectofinal to javafx.fxml;
    exports estructuradatos.proyectofinal;
}