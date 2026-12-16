module cl.duoc.distribuidoraplimplim {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.distribuidoraplimplim to javafx.fxml;
    exports cl.duoc.distribuidoraplimplim;
    exports cl.duoc.distribuidoraplimplim.controller;
    opens cl.duoc.distribuidoraplimplim.controller to javafx.fxml;
    opens cl.duoc.distribuidoraplimplim.models to javafx.base;
}