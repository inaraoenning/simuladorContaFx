module atividadesfx.contaluz {
    requires javafx.controls;
    requires javafx.fxml;


    opens atividadesfx.contaluz to javafx.fxml;
    exports atividadesfx.contaluz;
}