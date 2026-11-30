package gestion.d.une.agence.bancaire;

import DAOController.CompteDAOImpl;

public class Main {
    public static void main(String[] args) {
        CompteDAOImpl dao = new CompteDAOImpl();

        // 1. Création d'un compte courant
        CompteCourant cc = new CompteCourant(1, "Alice", 1500.0, 500.0);
        dao.insert(cc);
        cc.deposer(200);
        cc.retirer(1800);
        
        // 2. Création d'un compte épargne
        CompteEpargne ce = new CompteEpargne(2, "Bob", 5000.0, 3.5);
        dao.insert(ce);
        
        // 3. Affichage depuis la BDD
        System.out.println("--- Comptes en base ---");
        for (CompteBancaire c : dao.select()) {
            c.afficherDetails();
        }
        
        // 4. Opérations locales
        System.out.println("\n--- Opérations locales ---");
        cc.afficherDetails();
        ce.afficherDetails();
    }
}