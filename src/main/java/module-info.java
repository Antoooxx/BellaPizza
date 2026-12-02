module com.example.bellapizza {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.sql;


    opens com.example.bellapizza to javafx.fxml;
    exports com.example.bellapizza;
}