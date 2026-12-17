package dao;


import modele.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// TOUT LE CRUD DE la table FILM ICI !
public class FilmDAO {
    public ArrayList<Film> lister() throws SQLException{
        ArrayList<Film> f = new ArrayList<>();
        String sql = "select * from film ORDER BY annee, titre";
        try(Connection connexion = Connexion.ouvrir();
            PreparedStatement requete = connexion.prepareStatement(sql);
            ResultSet resultat = requete.executeQuery()){
            while (resultat.next()){
                f.add(lireFilm(resultat));
            }
        }
        return f;
    }

    public void ajouter(Film film) throws SQLException{
        String sql = "INSERT INTO film (titre, titre_original,realisateur, annee, duree, image,description)"
                + "VALUES (?,?,?,?,?,?,?) RETURNING id";
        try(Connection connexion = Connexion.ouvrir();
            PreparedStatement requete = connexion.prepareStatement(sql)){
            remplir(requete,film);
            try(ResultSet resultat = requete.executeQuery()){
                resultat.next();
                film.setId(resultat.getInt("id"));
            }

        }
    }

    // finction de recherche
    public Film chercher(String titre) throws SQLException{
        String sql = "SELECT * from film where LOWER(titre) = LOWER(?)";
        try(Connection connexion = Connexion.ouvrir();
            PreparedStatement requete = connexion.prepareStatement(sql)){
            requete.setString(1,titre);
            try(ResultSet resultat = requete.executeQuery()){
                if(resultat.next()){
                    return lireFilm(resultat);
                }
                return null;
            }
        }
    }

    public void supprimer(Film film) throws SQLException{
        String sql = "DELETE FROM film WHERE id = ?";
        try(Connection connexion = Connexion.ouvrir();
            PreparedStatement requete = connexion.prepareStatement(sql)){
            requete.setInt(1,film.getId());
            requete.executeUpdate();
        }
    }

    private void remplir(PreparedStatement requete, Film film) throws SQLException{
        requete.setString(1, film.getTitre());
        requete.setString(2, film.getTitreOriginal());
        requete.setString(3, film.getRealisateur());
        requete.setInt(4, film.getAnnee());
        requete.setInt(5, film.getDuree());
        requete.setString(6, film.getImage());
        requete.setString(7, film.getDescription());
    }



    private Film lireFilm(ResultSet resultat) throws SQLException{
        Film f = new Film(
                resultat.getString("titre"),
                resultat.getString("titre_original"),
                resultat.getString("realisateur"),
                resultat.getInt("annee"),
                resultat.getInt("duree"),
                resultat.getString("image"),
                resultat.getString("description")
        );
        f.setId(resultat.getInt("id"));
        return f;
    }

    public void modifier(Film film) throws SQLException{
        String sql = "UPDATE film SET titre = ?, titre_original = ?, realisateur = ?, annee = ? ,"
                + " duree = ?, image = ?, description = ? WHERE id = ?";
        try(Connection connexion = Connexion.ouvrir();
            PreparedStatement requete = connexion.prepareStatement(sql)){
            remplir(requete, film);
            requete.setInt(8,film.getId());
            requete.executeUpdate();
        }
    }

}
