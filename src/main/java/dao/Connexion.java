package dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.Reader;

public class Connexion {

    private static final Path FICHIER = Path.of("config.properties");

    public static Connection ouvrir() throws SQLException{
        Properties config = lireConfig();
        return DriverManager.getConnection(
                config.getProperty("url"),
                config.getProperty("utilisateur"),
                config.getProperty("motDePasse")
        );
    }

    private static Properties lireConfig() throws SQLException{
        Properties config = new Properties();
        try(Reader lecteur = Files.newBufferedReader(FICHIER)){
            config.load(lecteur);
        }catch(IOException e){
            throw new SQLException("Fichier introuvable : "+ FICHIER.toAbsolutePath());
        }
        return config;
    }

}
