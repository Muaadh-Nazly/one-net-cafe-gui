module com.example.cw_test_1601 {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.fontawesome5;
    requires org.kordamp.ikonli.javafx;
    requires java.desktop;


    opens com.example.cw_test_1601 to javafx.fxml;
    exports com.example.cw_test_1601;
}