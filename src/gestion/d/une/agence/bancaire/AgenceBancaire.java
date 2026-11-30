package gestion.d.une.agence.bancaire;

import java.util.ArrayList;

public class AgenceBancaire {
    private ArrayList<CompteBancaire> comptes;

    public AgenceBancaire() {
        this.comptes = new ArrayList<>();
    }

    public void ajouterCompte(CompteBancaire c) { comptes.add(c); }

    public CompteBancaire rechercherCompte(int id) {
        for (CompteBancaire c : comptes) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public boolean supprimerCompte(int id) {
        CompteBancaire c = rechercherCompte(id);
        if (c != null) { comptes.remove(c); return true; }
        return false;
    }

    public void afficherComptes() {
        for (CompteBancaire c : comptes) c.afficherDetails();
    }
}