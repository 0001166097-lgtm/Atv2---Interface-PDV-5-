module com.example.paginalogin {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.paginalogin to javafx.fxml;
    exports com.example.paginalogin;
}