module ogr.interface_graficar {
    requires javafx.controls;
    requires javafx.fxml;


    opens ogr.interface_graficar to javafx.fxml;
    exports ogr.interface_graficar;
    exports ogr.interface_graficar.controller;
    opens ogr.interface_graficar.controller to javafx.fxml;
}