module com.dozza.cardfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;
    requires java.prefs;
    requires lombok;
    requires retrofit2;
    requires okhttp3;
    requires retrofit2.converter.jackson;
    requires jjwt;


    opens com.maxars.cardfx to javafx.fxml;
    exports com.maxars.cardfx;
    exports com.maxars.cardfx.controller to javafx.fxml;
    opens com.maxars.cardfx.controller to javafx.fxml;
    exports com.maxars.cardfx.dto to com.fasterxml.jackson.databind;
    exports com.maxars.cardfx.model to com.fasterxml.jackson.databind;
    opens com.maxars.cardfx.model to javafx.base;
}