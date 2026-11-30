package gestion.d.une.agence.bancaire;

public abstract class CompteBancaire implements OperationBancaire {
    protected int id;
    protected String titulaire;
    protected double solde;

    public CompteBancaire(int id, String titulaire, double solde) {
        this.id = id;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public int getId() { 
        return id; }
    public void setId(int id) { 
        this.id = id;
    }
    public String getTitulaire() { 
        return titulaire; }
    public void setTitulaire(String titulaire) { 
        this.titulaire = titulaire; }
    public double getSolde() { 
        return solde; }
    public void setSolde(double solde) { 
        this.solde = solde; }

    public abstract double calculerInterets();
    public abstract void afficherDetails();
}