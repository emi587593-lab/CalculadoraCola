module ec.edu.espoch.javafxestructuras {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.javafxestructuras to javafx.fxml;
    opens ec.edu.espoch.javafxestructuras.Controlador.Interfaz to javafx.fxml;

    exports ec.edu.espoch.javafxestructuras;
    exports ec.edu.espoch.javafxestructuras.Controlador.Interfaz;
}
