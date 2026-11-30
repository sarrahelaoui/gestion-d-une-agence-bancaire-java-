package gestion.d.une.agence.bancaire;

public class CompteCourant extends CompteBancaire {
    private double decouvertAutorise;

    public CompteCourant(int id, String titulaire, double solde, double decouvertAutorise) {
        super(id, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    public double getDecouvertAutorise() { 
        return decouvertAutorise; }
    public void setDecouvertAutorise(double decouvertAutorise) { 
        this.decouvertAutorise = decouvertAutorise; }

    @Override
    public void deposer(double montant) { 
        this.solde += montant; }

    @Override
    public void retirer(double montant) {
        if (this.solde - montant >= -decouvertAutorise) {
            this.solde -= montant;
        } else {
            System.out.println("Retrait refusé : découvert autorisé dépassé.");
        }
    }

    @Override
    public double calculerInterets() { 
        return this.solde * 0.01; }

    @Override
    public void afficherDetails() {
        System.out.println("Compte Courant [ID: " + id + ", Titulaire: " + titulaire + 
                           ", Solde: " + solde + ", Découvert: " + decouvertAutorise + "]");
    }
}