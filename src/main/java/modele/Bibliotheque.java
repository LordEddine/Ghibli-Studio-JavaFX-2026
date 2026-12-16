package modele;

import java.util.ArrayList;

public class Bibliotheque {

    private ArrayList<Film> films = new ArrayList<>();

    // CRUD
    // C --> Create --> Ajout de film dans la bibliothque
    public void ajouter(Film f){
        Film existant = chercher(f.getTitre());
        if(existant != null){
            throw new IllegalArgumentException("Le Film "+f.getTitre()+ " est deja dans la bibliotheque");
        }
        films.add(f);
    }

    // Le film qui porte ce titre (sans tenir compte des majuscule), ou null
    public Film chercher(String titre){
        for(Film f : films){
            if(f.getTitre().equalsIgnoreCase(titre.trim())) {
                return f;
            }
        }
        return null;
    }

    // U --> CRUD --> Update
    public void remplacer(Film ancien, Film nouveau){
        Film existant = chercher(nouveau.getTitre());
        if(existant != null){
            throw new IllegalArgumentException("Le Film "+ nouveau.getTitre()+" est deja dans la bibliotheque");
        }

        int position = films.indexOf(ancien);
        films.set(position, nouveau);
    }

    // R --> CRUD --> Read
    public ArrayList<Film> getFilms(){return new ArrayList<>(films);}

    // D -- CRUD --> Delete
    public void supprimer(Film f){films.remove(f);}


}
