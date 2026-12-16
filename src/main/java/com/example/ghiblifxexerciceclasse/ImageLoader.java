package com.example.ghiblifxexerciceclasse;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ImageLoader {

    private static final Path DOSSIER = Path.of("images");

    // return --> images/totoro.jpg
    public static String telecharger(String adresse) throws IOException{
        Files.createDirectories(DOSSIER); // il cree le dossier /images si il n'existe pas
        String nom = nomDuFichier(adresse);
        // ---> /images/totoro.jpg
        Path destination = DOSSIER.resolve(nom);

        try(InputStream entree = URI.create(adresse).toURL().openStream()){
            Files.copy(entree, destination, StandardCopyOption.REPLACE_EXISTING);
        }
        return "images/"+nom;
    }

    // on veut  recupere le nom du fichier a la fin de l'adresse apres le dernier "/"
    // sans ce qui suit un "?"
    //https://upload.wikimedia.org/wikipedia/en/0/02/My_Neighbor_Totoro_-_Tonari_no_Totoro_%28Movie_Poster%29.jpg
    private static String nomDuFichier(String adresse){
        String nom = adresse;
        int question = nom.indexOf("?");
        if(question >= 0){
            nom = nom.substring(0,question);
        }
        nom = nom.substring(nom.lastIndexOf("/")+1);
        if(nom.isEmpty()){
            nom = "image.jpg";
        }
        return nom;
    }
}
