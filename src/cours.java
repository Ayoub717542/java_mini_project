public class cours {
    int id_cours;
    String titre_cours;
    String description_cours;

    public static certification certification_cours;

    public int getid_cours() {
        return id_cours;
    }

    public String gettitre_cours() {
        return titre_cours;
    }

    public String getdescription_cours() {
        return description_cours;
    }

    public cours(int id_cours, String titre_cours, String description_cours) {
        this.id_cours = id_cours;
        this.titre_cours = titre_cours;
        this.description_cours = description_cours;
    }

    static void deliver_certificate(String name_certification, String type_certification, String field_certification){
        certification_cours = new certification(name_certification, type_certification, field_certification);
        System.out.println("CERTIFICATE DELIVERED : ");
        System.out.println("Nom: " +  name_certification);
        System.out.println("Type: " + type_certification);
        System.out.println("Domaine: " + field_certification);
    }
    public static void main(String[]args){
        cours cour = new cours(1,"development java","Cours pour apprendre la POO en Java");
        cour.deliver_certificate("Java Mastery", "Completion", "Informatique");
    }}
