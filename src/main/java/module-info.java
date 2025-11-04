module lk.ijse.socketpractical {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.socketpractical to javafx.fxml;
    exports lk.ijse.socketpractical;
}