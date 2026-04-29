package GestionDesNotes;

public class Main {

    public static void main (String[] args) {

        Universite u = new Universite("ENET'Com");

        String[] noms = {
                "Ali", "Amine", "Yasmine", "Souha", "Chaima",
                "Aziz", "Imen", "Koussay", "Ibrahim", "Firas"
        };

        Etudiant[] etudiants = new Etudiant[10];

        for (int i = 0; i < 10; i++) {

            etudiants[i] = new Etudiant(i + 1, noms[i], "Etudiant");

            // =====================================================
            // =============== UNITE 1 =============================
            // =====================================================

            unite info = new unite("Informatique", 3);

            matiere java = new matiere("Java POO", 3);
            java.ajouterNote(0, 12 + i);
            java.ajouterNote(1, 13 + i);
            java.ajouterNote(2, 14 + i);

            matiere algo = new matiere("Algorithmes", 2);
            algo.ajouterNote(0, 11 + i);
            algo.ajouterNote(1, 12 + i);
            algo.ajouterNote(2, 13 + i);

            info.ajouterMatiere(java);
            info.ajouterMatiere(algo);

            // =====================================================
            // =============== UNITE 2 =============================
            // =====================================================

            unite maths = new unite("Mathematiques", 2);

            matiere analyse = new matiere("Analyse", 2);
            analyse.ajouterNote(0, 10 + i);
            analyse.ajouterNote(1, 11 + i);
            analyse.ajouterNote(2, 12 + i);

            matiere proba = new matiere("Probabilites", 2);
            proba.ajouterNote(0, 13 + i);
            proba.ajouterNote(1, 12 + i);
            proba.ajouterNote(2, 14 + i);

            maths.ajouterMatiere(analyse);
            maths.ajouterMatiere(proba);

            // =====================================================
            // =============== AFFECTATION =========================
            // =====================================================

            etudiants[i].ajouterUnite(info);
            etudiants[i].ajouterUnite(maths);

            u.ajouterEtudiant(etudiants[i]);
        }

        // =====================================================
        // =============== AFFICHAGE ===========================
        // =====================================================

        System.out.println("=== AFFICHAGE ALI ===");
        etudiants[0].afficher();

        // =====================================================
        // =============== RECHERCHE ===========================
        // =====================================================

        System.out.println("\n=== RECHERCHE ETUDIANT ===");

        Etudiant trouve = u.rechercher(3);

        if (trouve != null) {
            System.out.println("Etudiant trouve : " + trouve.nom);
        } else {
            System.out.println("Non trouve");
        }

        // =====================================================
        // =============== MODIFICATION ========================
        // =====================================================

        System.out.println("\n=== MODIFICATION NOTE ===");

        etudiants[0].unites[0].matieres[0].ajouterNote(0, 18);

        System.out.println("Nouvelle moyenne Java : " +
                etudiants[0].unites[0].matieres[0].moyenne());

        // =====================================================
        // =============== SUPPRESSION =========================
        // =====================================================

        System.out.println("\n=== SUPPRESSION MATIERE ===");

        etudiants[0].unites[0].supprimerMatiere("Java POO");

        etudiants[0].afficher();

        // =====================================================
        // =============== STATISTIQUES ========================
        // =====================================================

        System.out.println("\n=== STATISTIQUES ===");

        u.statistiques();
    }
}