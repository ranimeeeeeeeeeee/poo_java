package ex3;

public class voiture extends vehicule {
	private double cylindree;
    private int nbPortes;
    private double puissance;
    private double kilometrage;

    public voiture(String marque, int date, double prix, double cyl, int portes, double puis, double km) {
        super(marque, date, prix); 
        this.cylindree = cyl;
        this.nbPortes = portes;
        this.puissance = puis;
        this.kilometrage = km;
    }

    
    
    @Override
    public void affiche() {
        super.affiche();
        System.out.println("Cylindrée : " + cylindree + " | Portes : " + nbPortes);
        System.out.println("Puissance : " + puissance + " | KM : " + kilometrage);
    }
    
    
    public void concatenation() {
        System.out.println("Concaténation : " + marque + "C");
    }
    
    public void calculePrix() {
        double val = (int)(kilometrage / 10000) * 0.05; 
        if (marque.equals("Renault") || marque.equals("Fiat")) val += 0.10; 
        if (marque.equals("Ferrari") || marque.equals("Porsche")) val -= 0.20; 
        
        this.prixCourant = Math.max(0, prixAchat * (1 - val));
    }
}

