package ex4;

public class TestParcousTableau {
    public static void main(String[] args) {
        // 1. Création d'un objet ParcoursTableau de taille 10
        ParcoursTableau monTableau = new ParcoursTableau(10);

        // 2. Remplissage aléatoire
        monTableau.remplir();

        // 3. Affichage du tableau
        monTableau.affiche();

        // 4. Test des calculs
        System.out.println("Somme des éléments : " + monTableau.somme());
        System.out.println("Moyenne des éléments : " + monTableau.moyenne());
        System.out.println("Valeur maximale : " + monTableau.max());
        System.out.println("Valeur minimale : " + monTableau.min());

        // 5. Test de la recherche
        int valeurCherchee = 50; // Vous pouvez tester avec une autre valeur
        int indice = monTableau.recherche(valeurCherchee);
        
        if (indice != -1) {
            System.out.println("La valeur " + valeurCherchee + " est à l'indice : " + indice);
        } else {
            System.out.println("La valeur " + valeurCherchee + " n'est pas dans le tableau.");
        }
    }
}