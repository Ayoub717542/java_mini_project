public class instructeurs {
    int id_instructeur;
    String nom_instructeur;
    String prenom_instructeur;
    String specialite_instructeur;


    public instructeurs(int id_instructeur,String nom_instructeur,String prenom_instructeur,String specialite_instructeur) {
        this.id_instructeur = id_instructeur;
        this.nom_instructeur = nom_instructeur;
        this.prenom_instructeur = prenom_instructeur;
        this.specialite_instructeur = specialite_instructeur;
    }


    public int getid_instructeur() {
        return id_instructeur;
    }

    public String getnom_instructeur() {
        return nom_instructeur;
    }
    public String getprenom_instructeur() {
        return prenom_instructeur;
    }
    public String getspecialite_instructeur() {
        return specialite_instructeur;
    }
}
