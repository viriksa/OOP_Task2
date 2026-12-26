module com.cgvsu.rasterizationfxapp {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.cgvsu.rasterization;
    exports com.cgvsu.rasterizationfxapp;
    opens com.cgvsu.rasterizationfxapp to javafx.fxml;
}
