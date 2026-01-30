module com.maisonneuve.neonjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.maisonneuve.neonjavafx to javafx.fxml;
    exports com.maisonneuve.neonjavafx;
}