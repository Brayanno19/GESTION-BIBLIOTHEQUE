module com.three_way.gestionbibliotheque {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.three_way.gestionbibliotheque to javafx.fxml;
    exports com.three_way.gestionbibliotheque;

    opens  com.three_way.gestionbibliotheque.controller to javafx.fxml;
    exports com.three_way.gestionbibliotheque.controller;

    opens com.three_way.gestionbibliotheque.models.entites to javafx.base ,javafx.controls;
    exports com.three_way.gestionbibliotheque.models.entites;
}