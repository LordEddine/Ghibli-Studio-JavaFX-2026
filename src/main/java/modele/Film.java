package modele;

public class Film {
    private int id;
    private String titre;
    private String titreOriginal;
    private String realisateur;
    private int annee;
    private int duree;
    private String image;
    private String description;

    public Film(String titre, String titreOriginal, String realisateur, int annee, int duree,
                String image, String description) {
        if(titre.trim().isEmpty()){
            throw new IllegalArgumentException("Le titre est obligatoire");
        }
        if(realisateur.trim().isEmpty()){
            throw new IllegalArgumentException("Le realisateur est obligatoire");
        }
        if(annee < 1984 || annee > 2030){
            throw new IllegalArgumentException("L'annee doit etre entre 1984 et 2030");
        }
        if(duree < 1 || duree > 300){
            throw new IllegalArgumentException("La duree doit etre entre 1 et 300 minutes");
        }
        this.titre = titre;
        this.titreOriginal = titreOriginal;
        this.realisateur = realisateur;
        this.annee = annee;
        this.duree = duree;
        this.image = image;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public String getTitreOriginal() {
        return titreOriginal;
    }

    public String getRealisateur() {
        return realisateur;
    }

    public int getAnnee() {
        return annee;
    }

    public int getDuree() {
        return duree;
    }

    public String getImage() {
        return image;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString(){return titre +" ( "+annee+" ) ";}
}
