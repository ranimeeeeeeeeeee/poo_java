package ex3;

public class vehicule {
    protected String marque;
    protected int dateAchat; 
    protected double prixAchat, prixCourant; 

    public vehicule(String marque, int dateAchat, double prixAchat) {
        this.marque = marque;
        this.dateAchat = dateAchat;
        this.prixAchat = prixAchat; 
    }

    public void affiche() {
        System.out.println("Marque : " + marque);
        System.out.println("Date d'achat : " + dateAchat);
        System.out.println("Prix d'achat : " + prixAchat + " DT");
        System.out.println("Prix courant : " + prixCourant + " DT");}
    
    public void calculePrix() {
        this.prixCourant = this.prixAchat;
    }
}