import java.util.ArrayList;

public class gestion_online_cours {

    private String nom;
    private String email;
    private String address;

//Arrays list
    private ArrayList<etudients> etudients;
    private ArrayList<payments> payments;
    private ArrayList<instructeurs> instructeurs;
    private ArrayList<cours> cours;

//create Arraylists for each class
    public gestion_online_cours(){
        etudients = new ArrayList<>();
        payments = new ArrayList<>();
        instructeurs = new ArrayList<>();
        cours = new ArrayList<>();
    }


    public gestion_online_cours(String nom, String email, String address) {
        this.nom = nom;
        this.email = email;
        this.address = address;
    }

    //method for add new students to an Array list
    void inscrire_etudients(int student_id, String student_nom, String student_prenom, String student_email) {
        etudients etudient = new etudients (student_id,student_nom,student_prenom,student_email);
        etudients.add(etudient);
    }


//this one for show the list of coures
    void add_cours(int id_cours, String titre_cours, String description_cours) {
        cours coure = new cours(id_cours,titre_cours,description_cours);
        cours.add(coure);

    }
    void afficher_cours(){
        System.out.println("la list de cours inscrit:");
        for (cours coure : cours ) {
            System.out.println("\n");
            System.out.println("ID: " + coure.getid_cours());
            System.out.println("Titre: " + coure.gettitre_cours());
            System.out.println("Description: " + coure.getdescription_cours());
        }
    }


    //add instructeurs
    void assigneIntructeur(int id_instructeur,String nom_instructeur,String prenom_instructeur,String specialite_instructeur){
        instructeurs instructeur = new instructeurs(id_instructeur,nom_instructeur,prenom_instructeur,specialite_instructeur);
        instructeurs.add(instructeur);
    }
    //display instructeurs
    void afficher_instructeurs(){
        System.out.println("la list de Instructeur inscrit:");
        for (instructeurs inst : instructeurs ) {
            System.out.println("\n");
            System.out.println("ID: " + inst.getid_instructeur());
            System.out.println("Nom: " + inst.getnom_instructeur());
            System.out.println("Prenom: " + inst.getprenom_instructeur());
            System.out.println("Specialite: " + inst.getspecialite_instructeur());
        }
    }


    // add payment
    void ajouter_payment(double montant, String date_paiement, String modePaiement){
        payments payment = new payments(montant,date_paiement,modePaiement);
        payments.add(payment);
    }
    // display payment
    void afficher_payment(){
        System.out.println("La liste de payment inscrit:");
        for (payments pay : payments ) {
            System.out.println("\n");
            System.out.println("Montant: " + pay.getMontant());
            System.out.println("Date: " + pay.getDatePaiement());
            System.out.println("Mode: " + pay.getModePaiement());
        }
    }
}
