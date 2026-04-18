package ex5;


public class rectanglecoloree extends rectangle {
    private int couleur; 

    public rectanglecoloree() {
        super();
        this.couleur = 1; // Code couleur par défaut
    }

    @Override
    public void affiche() { 
        super.affiche();
        System.out.println("Couleur : " + couleur);
    }
}
