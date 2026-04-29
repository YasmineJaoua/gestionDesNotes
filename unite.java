package GestionDesNotes;

public class unite {

    String nom;
    double coefficient;

    matiere[] matieres = new matiere[5];
    int nbMatieres = 0;

    public unite(String nom, double coefficient) {
        this.nom = nom;
        this.coefficient = coefficient;
    }

    public void ajouterMatiere(matiere m) {
        if (nbMatieres < matieres.length) {
            matieres[nbMatieres] = m;
            nbMatieres++;
        }
    }

    public boolean supprimerMatiere(String nom) {

        for (int i = 0; i < nbMatieres; i++) {

            if (matieres[i].nom.equals(nom)) {

                for (int j = i; j < nbMatieres - 1; j++) {
                    matieres[j] = matieres[j + 1];
                }

                matieres[nbMatieres - 1] = null;
                nbMatieres--;

                return true;
            }
        }

        return false;
    }

    public double moyenneUnite() {

        if (nbMatieres == 0) return 0;

        double somme = 0;
        double coeffTotal = 0;

        for (int i = 0; i < nbMatieres; i++) {
            somme += matieres[i].moyenne() * matieres[i].coefficient;
            coeffTotal += matieres[i].coefficient;
        }

        return (coeffTotal == 0) ? 0 : somme / coeffTotal;
    }
}
