module com.example.ghiblifxexerciceclasse {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql; // cette ligne c'est pour JDBC


    opens com.example.ghiblifxexerciceclasse to javafx.fxml;
    exports com.example.ghiblifxexerciceclasse;
}