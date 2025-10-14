module com.example.fumblefrontend {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fumblefrontend to javafx.fxml;
    exports com.example.fumblefrontend;
}