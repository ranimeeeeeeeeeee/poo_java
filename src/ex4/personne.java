package ex4;

public class personne {
	protected String nom;
    public personne(String nom) { this.nom = nom; }
    public void affiche() { System.out.println("Je suis " + nom); }
}
