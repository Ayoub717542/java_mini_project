import java.util.ArrayList;

public class etudients {
private int student_id;
private String name_student;
private String prenom_student;
private String email_student;

    public etudients(int studentId, String studentNom, String studentPrenom, String studentEmail) {
        this.student_id = studentId;
        this.name_student = studentNom;
        this.prenom_student = studentPrenom;
        this.email_student = studentEmail;

    }
    public static void add(ArrayList<etudients> etudient) {
        payments.add(etudient);

    }
}
