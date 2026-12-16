package com.example.ghiblifxexerciceclasse;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import modele.Bibliotheque;
import modele.Film;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class HelloController {
    @FXML
    private TableView<Film> tableFilms;

    @FXML
    private TableColumn<Film, String> colTitre;
    @FXML
    private TableColumn<Film, Integer> colAnnee;
    @FXML
    private TableColumn<Film, String> colRealisateur;
    @FXML
    private TableColumn<Film, Integer> colDuree;

    @FXML
    private ImageView affiche;

    @FXML
    private TextField champTitre;
    @FXML
    private TextField champOriginal;
    @FXML
    private TextField champRealisateur;
    @FXML
    private TextField champAnnee;
    @FXML
    private TextField champDuree;
    @FXML
    private TextField champImage;
    @FXML
    private TextArea champDescription;

    @FXML
    private Label compteur;
    @FXML
    private Label message;

    private Bibliotheque bibliotheque = Outils.creerBibliotheque();

    @FXML
    private void initialize(){
        // Etape du Read de chaque colonne
        colTitre.setCellValueFactory(ligne -> new SimpleStringProperty(ligne.getValue().getTitre()));
        colAnnee.setCellValueFactory(ligne -> new SimpleObjectProperty<>(ligne.getValue().getAnnee()));

        colRealisateur.setCellValueFactory(ligne -> new SimpleStringProperty(ligne.getValue().getRealisateur()));
        colDuree.setCellValueFactory(ligne -> new SimpleObjectProperty<>(ligne.getValue().getDuree()));

        tableFilms.getSelectionModel().selectedItemProperty().addListener((observable, ancien, nouveau)->{
            if(nouveau != null){
                afficherFilm(nouveau);
            }
        });
        rafraichir();
    }

    private String preparerAffiche(String saisie) throws IOException {
        String texte = saisie.trim();

        if(texte.startsWith("http")){
            return ImageLoader.telecharger(texte);
        }

        if(!texte.isEmpty() && !Files.exists(Path.of(texte))){
            throw new IllegalArgumentException("L'affiche doit etre une adresse Internet (http..) ou un fichier du dossier /images");
        }

        return texte;
    }

    private Film lireFormulaire() throws IOException {
        int annee = Integer.parseInt(champAnnee.getText().trim());
        int duree = Integer.parseInt(champDuree.getText().trim());
        String image = preparerAffiche(champImage.getText());
        Film f = new Film(champTitre.getText().trim(),champOriginal.getText().trim(), champRealisateur.getText().trim(), annee, duree,
        image, champDescription.getText());
        return f;
    }

    // la partie CRUD

    // C du CRUD
    @FXML
    private void ajouter(){
        try{
            Film f = lireFormulaire();
            bibliotheque.ajouter(f);
            rafraichir();
            tableFilms.getSelectionModel().select(f);
            message.setText("Film < "+f.getTitre()+" > ajouté");
        }catch(NumberFormatException e){
            erreur("L'annee et la duree doivent etre des nombres entiers");
        }catch(IllegalArgumentException e){
            erreur(e.getMessage());
        }catch(IOException e){
            erreur("Telechargement impossible : "+ e.getMessage());
        }
    }

    private void erreur(String texte){
        Alert alerte = new Alert(Alert.AlertType.ERROR);
        alerte.setTitle("Bibliotheque Ghibli");
        alerte.setHeaderText("Film Refuse");
        alerte.setContentText(texte);
        alerte.showAndWait();
    }

    private void rafraichir(){
        tableFilms.getItems().setAll(bibliotheque.getFilms());
        compteur.setText("Films : "+bibliotheque.getFilms().size());
    }

    private void afficherFilm(Film film){
        champTitre.setText(film.getTitre());
        champOriginal.setText(film.getTitreOriginal());
        champRealisateur.setText(film.getRealisateur());
        champDuree.setText(String.valueOf(film.getDuree()));
        champAnnee.setText(String.valueOf(film.getAnnee()));
        champImage.setText(film.getImage());
        champDescription.setText(film.getDescription());
        afficherAffiche(film.getImage());
    }

    private void afficherAffiche(String chemin){
        if(chemin.isEmpty()){
            affiche.setImage(null);
        }else{
            affiche.setImage(new Image(Path.of(chemin).toUri().toString()));
        }
    }

    @FXML
    private void vider(){
        tableFilms.getSelectionModel().clearSelection();
        champTitre.clear();
        champOriginal.clear();
        champRealisateur.clear();
        champAnnee.clear();
        champDuree.clear();
        champImage.clear();
        champDescription.clear();
        affiche.setImage(null);
    }

    // U de DRUD
    @FXML
    private void modifier(){
        Film f = tableFilms.getSelectionModel().getSelectedItem();
        if(f == null){
            message.setText("Choisissez un film a modifie !");
            return;
        }

        try{
            Film nouveauFilm = lireFormulaire();
            bibliotheque.remplacer(f, nouveauFilm);
            rafraichir();
            tableFilms.getSelectionModel().select(nouveauFilm);
            message.setText("Film : < "+f.getTitre()+" > modifie");
        }catch (NumberFormatException e) {
            erreur("L'annee et la duree doivent etre en entier");
        }catch(IOException e){
            erreur("Impossible de modifier !");
        }catch(IllegalArgumentException e){
            erreur("Impossible de modifier "+e.getMessage());
        }
    }

    @FXML
    private void supprimer(){
        Film f = tableFilms.getSelectionModel().getSelectedItem();
        if(f == null){
            message.setText("Impossible de supprimer ! Il faut selectionner un film");
            return;
        }

        Alert question = new Alert(Alert.AlertType.CONFIRMATION);
        question.setTitle("Suppression de film");
        question.setHeaderText("Supprimer < "+f.getTitre()+" > ?");
        question.setContentText("Cette action est definitive !");

        Optional<ButtonType> reponse = question.showAndWait();
        if(reponse.isPresent() && reponse.get() == ButtonType.OK){
            bibliotheque.supprimer(f);
            rafraichir();
            vider();
            message.setText("Film < "+f.getTitre()+" > est supprime !");
        }else{
            message.setText("Suppression annulee");
        }

    }


















}
