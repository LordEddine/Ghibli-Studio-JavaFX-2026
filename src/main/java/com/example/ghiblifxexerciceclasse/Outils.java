package com.example.ghiblifxexerciceclasse;

import modele.Bibliotheque;
import modele.Film;

public class Outils {

    public static Bibliotheque creerBibliotheque(){
        Bibliotheque b = new Bibliotheque();
        b.ajouter(new Film("Mon voisin Totoro","Tonari no totoro","Hayao Miyazaki",1988,86
        ,"","Decouverte de Totoro par deux soeurs"));
        return b;
    }
}
