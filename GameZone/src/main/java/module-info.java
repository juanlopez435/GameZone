module com.gamezone.gamezone {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens com.gamezone.gamezone to javafx.fxml;
    opens com.gamezone.gamezone.model to com.google.gson;


    exports com.gamezone.gamezone;

}