package GestionDesNotes;

public class Universite {

    String nom;
    Etudiant[] etudiants = new Etudiant[50];
    int nbEtudiants = 0;

    public Universite(String nom) {
        this.nom = nom;
    }

    public void ajouterEtudiant(Etudiant e) {
        if (nbEtudiants < etudiants.length) {
            etudiants[nbEtudiants] = e;
            nbEtudiants++;
        }
    }

    public Etudiant rechercher(int id) {
        for (int i = 0; i < nbEtudiants; i++) {
            if (etudiants[i].id == id) {
                return etudiants[i];
            }
        }
        return null;
    }

    public double moyenneUniversite() {

        if (nbEtudiants == 0) return 0;

        double somme = 0;

        for (int i = 0; i < nbEtudiants; i++) {
            somme += etudiants[i].moyenneGenerale();
        }

        return somme / nbEtudiants;
    }

    public Etudiant meilleurEtudiant() {

        if (nbEtudiants == 0) return null;

        Etudiant best = etudiants[0];

        for (int i = 1; i < nbEtudiants; i++) {
            if (etudiants[i].moyenneGenerale() > best.moyenneGenerale()) {
                best = etudiants[i];
            }
        }

        return best;
    }

    public void statistiques() {

        System.out.println("Nombre etudiants: " + nbEtudiants);
        System.out.println("Moyenne universite: " + moyenneUniversite());

        Etudiant best = meilleurEtudiant();

        if (best != null) {
            System.out.println("Meilleur etudiant: " + best.nom);
        } else {
            System.out.println("Aucun etudiant");
        }
    }
}