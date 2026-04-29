package GestionDesNotes;

public class Note {

    String type;   // DS, TP, EXAMEN
    double valeur;
    double coefficient;

    public Note(String type, double valeur, double coefficient) {
        this.type = type;
        this.valeur = valeur;
        this.coefficient = coefficient;
    }
}