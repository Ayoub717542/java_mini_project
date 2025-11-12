public class main_classe {
    public static void main(String []args){
        gestion_online_cours gestion = new gestion_online_cours();
        gestion.add_cours(1,"system d'un application","est une model plus important");

        cours.deliver_certificate("java","Completion","Informatique");
        if(cours.certification_cours != null){
            System.out.println("Certificate name: " + cours.certification_cours.getNamecertificate());
        }else{
            System.out.println("No course, so no certificate can be delivered!");
        }

        gestion.afficher_cours();
        //gestion.inscrire_etudients(1,"Ayoub","Hadi","Ayoubhadi@gmail.com");
        //gestion.inscrire_etudients(2,"sami","bolman","samihadi@gmail.com");
        //gestion.assigneIntructeur(1,"amin","bano","development informatique");
        //gestion.assigneIntructeur(2,"samira","nano","development");
        //gestion.ajouter_payment(10340,"12/02/2024","cart");
        //gestion.ajouter_payment(2324,"12/02/2022","cart");
        //gestion.ajouter_payment(434,"12/04/2020","cart");
        //gestion.afficher_cours();



    }
}
