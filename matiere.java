package GestionDesNotes;

public class matiere {

    String nom;
    double coefficient;

    Note[] notes = new Note[3];

    double coeffDS = 0.3;
    double coeffTP = 0.2;
    double coeffEXAM = 0.5;

    public matiere(String nom, double coefficient) {
        this.nom = nom;
        this.coefficient = coefficient;
    }

    public void ajouterOuModifierNote(int type, double valeur) {

        String nomType = "";
        double coeff = 0;

        if (type == 0) {
            nomType = "DS";
            coeff = coeffDS;
        }
        else if (type == 1) {
            nomType = "TP";
            coeff = coeffTP;
        }
        else if (type == 2) {
            nomType = "EXAMEN";
            coeff = coeffEXAM;
        }
        else return;

        // modification si existe
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] != null && notes[i].type.equals(nomType)) {
                notes[i].valeur = valeur;
                return;
            }
        }

        // sinon ajout
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] == null) {
                notes[i] = new Note(nomType, valeur, coeff);
                return;
            }
        }
    }

    public double moyenne() {

        double somme = 0;
        double coeffTotal = 0;

        for (int i = 0; i < notes.length; i++) {

            if (notes[i] != null) {
                somme += notes[i].valeur * notes[i].coefficient;
                coeffTotal += notes[i].coefficient;
            }
        }

        return (coeffTotal == 0) ? 0 : somme / coeffTotal;
    }

    public void ajouterNote(int type, double valeur)
    {
        String nomType = "";
        double coeff = 0;

        if (type == 0) {
            nomType = "DS";
            coeff = coeffDS;
        }
        else if (type == 1) {
            nomType = "TP";
            coeff = coeffTP;
        }
        else if (type == 2) {
            nomType = "EXAMEN";
            coeff = coeffEXAM;
        }
        else {
            return; // type invalide
        }

        // 1. Modifier si la note existe déjà
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] != null && notes[i].type.equals(nomType)) {
                notes[i].valeur = valeur;
                return;
            }
        }

        // 2. Sinon ajouter dans une case vide
        for (int i = 0; i < notes.length; i++) {
            if (notes[i] == null) {
                notes[i] = new Note(nomType, valeur, coeff);
                return;
            }
        }
    }
}