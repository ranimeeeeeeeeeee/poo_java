package ex5;

public class rectangle extends figure {
    protected double longueur; 
    protected double largeur; 

    public rectangle() { 
        super();
        this.longueur = 2.0;
        this.largeur = 1.0;
    }

    @Override
    public void affiche() { 
        super.affiche();
        System.out.println("Rectangle : " + longueur + " x " + largeur);
    }

    @Override
    public double surface() { 
        return longueur * largeur;
    }

    public double getLongueur() { return longueur; } 
    public double getLargeur() { return largeur; } 
    public void setLongueur(double l) { this.longueur = l; } 
    public void setLargeur(double l) { this.largeur = l; } 
}