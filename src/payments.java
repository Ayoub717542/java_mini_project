import java.util.ArrayList;

public class payments {
    double montant;
    String date_paiement;
    String modePaiement;

    public payments(double montant, String date_paiement, String modePaiement) {
        this.montant = montant;
        this.date_paiement = date_paiement;
        this.modePaiement = modePaiement;

    }

    public static void add(ArrayList<etudients> payment) {
        payments.add(payment);

    }

    public double getMontant() {
                    return montant;
    }

    public String getDatePaiement() {
        return date_paiement;
    }

    public String getModePaiement() {

        return modePaiement;
    }
}
