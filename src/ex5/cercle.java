package ex5;

public class cercle extends figure {
    protected double rayon; 

    public cercle() { 
        super();
        this.rayon = 1.0;
    }

    @Override
    public void affiche() { 
        super.affiche();
        System.out.println("Cercle de rayon : " + rayon);
    }

    @Override
    public double surface() { 
        return Math.PI * rayon * rayon;
    }
    public double getRayon() { return rayon; } 
    public void setRayon(double r) { this.rayon = r; } 
    
 
    public boolean estInterieur(double dx, double dy) { 
        // Calcul de la distance entre le point (px, py) et le centre (getX(), getY())
        // On utilise getX() et getY() car x et y sont privés dans la classe Figure 
        double dx = dx - getX(); 
        double dy = dy - getY(); 
        
        // Vérification : distance au carré <= rayon au carré
        return (dx * dx + dy * dy) <= (this.rayon * this.rayon); 
    }
}