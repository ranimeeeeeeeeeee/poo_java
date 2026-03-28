package ex4;

public class point {
	char nom;
	double abscisse;
	public point(char nom,double abscisse) {
		this.nom=nom;
		this.abscisse=abscisse;}
	public void afficher() {
		System.out.println("nom du point: "+nom);
		System.out.println("abscisse du point: "+abscisse);}
		
	public void translater(double tr) {
		this.abscisse+=tr;}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		point p=nex point('r',20);
		p.afficher();
		p.translater(8.0);
		p.afficher();

	}

}
