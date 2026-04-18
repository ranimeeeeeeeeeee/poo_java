package ex5;

public class objetGraphique {
    public static void main(String[] args) {
        // 2) Créer un tableau d'objets contenant des instances de chaque classe 
        figure[] tableau = new figure[4];
        
        tableau[0] = new figure(); 
        tableau[1] = new cercle(); 
        tableau[2] = new rectangle(); 
        tableau[3] = new rectanglecoloree();

        // 3) Afficher les informations de tous les objets du tableau 
        System.out.println(" Affichage des objets graphiques ");
        for (int i = 0; i < tableau.length; i++) {
            System.out.println("Objet n°" + (i + 1) + " :");
            tableau[i].affiche(); // Appelle la méthode affiche() spécifique à chaque classe 
            System.out.println("Surface : " + tableau[i].surface());

        }
    }
}
