package GestionDesNotes;

public class Etudiant {

    int id;
    String nom;
    String prenom;

    unite[] unites = new unite[10];
    int nbUnites = 0;

    public Etudiant(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    public void ajouterUnite(unite u) {
        /* nbre d unite mayfoutech 10 khater initializit ltableau mtaa unite fih 10 blayes*/
        if (nbUnites < unites.length) {
            unites[nbUnites] = u;
            nbUnites++;
        }
    }

    public double moyenneGenerale() {

        if (nbUnites == 0) return 0;

        double somme = 0;
        double coeffTotal = 0;

        for (int i = 0; i < nbUnites; i++) {
            somme += unites[i].moyenneUnite() * unites[i].coefficient;
            coeffTotal += unites[i].coefficient;
        }

        return (coeffTotal == 0) ? 0 : somme / coeffTotal;
    }

    public void afficher() {

        System.out.println("ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Prenom: " + prenom);

        for (int i = 0; i < nbUnites; i++) {

            System.out.println("\nUnite: " + unites[i].nom);

            for (int j = 0; j < unites[i].nbMatieres; j++) {

                matiere m = unites[i].matieres[j];

                System.out.println("  Matiere: " + m.nom);
                System.out.println("  Moyenne: " + String.format("%.2f", m.moyenne()));
            }
        }

        System.out.println("\nMoyenne generale: " +
                String.format("%.2f", moyenneGenerale()));
    }
}