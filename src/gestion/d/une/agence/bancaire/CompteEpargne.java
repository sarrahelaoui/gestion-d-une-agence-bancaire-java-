package gestion.d.une.agence.bancaire;

public class CompteEpargne extends CompteBancaire {
    private double tauxInteret;

    public CompteEpargne(int id, String titulaire, double solde, double tauxInteret) {
        super(id, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    public double getTauxInteret() { 
        return tauxInteret; }
    public void setTauxInteret(double tauxInteret) { 
        this.tauxInteret = tauxInteret; }

    @Override
    public void deposer(double montant) {
        this.solde += montant;
    }

    @Override
    public void retirer(double montant) {
        if (this.solde >= montant) {
            this.solde -= montant;
        } else {
            System.out.println("Retrait refusé : solde insuffisant.");
        }
    }

    @Override
    public double calculerInterets() {
        return this.solde * (tauxInteret / 100);
    }

    @Override
    public void afficherDetails() {
        System.out.println("Compte Epargne [ID: " + id + ", Titulaire: " + titulaire + 
                           ", Solde: " + solde + ", Taux: " + tauxInteret + "%]");
    }
}