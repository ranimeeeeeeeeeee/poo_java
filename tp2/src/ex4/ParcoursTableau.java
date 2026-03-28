package ex4;

import java.util.Random;

class ParcoursTableau {
    private int[] tab;
    // Constructeur : alloue un tableau de dimension n
    public ParcoursTableau(int n) {
        tab = new int[n];}
   
    /* méthode remplir : remplit le tableau par des valeurs générées 
       aléatoirement entre 0 et 100 */
    public void remplir() {
        Random rand = new Random();
        for (int i = 0; i < tab.length; i++) {
            // nextInt(101) génère un nombre entre 0 (inclus) et 101 (exclu)
            tab[i] = rand.nextInt(101);
        }
    }

    // méthode somme : calcule la somme des éléments du tableau
    public int somme() {
        int s = 0;
        for (int val : tab) {
            s += val;
        }
        return s;
    }

    /* méthode moyenne : calcule la moyenne des éléments du tableau */
    public float moyenne() {
        if (tab.length == 0) return 0;
        // On force le cast en float pour ne pas perdre la précision décimale
        return (float) somme() / tab.length;
    }

    // méthode max : retourne la plus grande valeur dans le tableau
    public int max() {
        int maximum = tab[0];
        for (int i = 1; i < tab.length; i++) {
            if (tab[i] > maximum) {
                maximum = tab[i];
            }
        }
        return maximum;
    }

    // méthode min : retourne la plus petite valeur dans le tableau
    public int min() {
        int minimum = tab[0];
        for (int i = 1; i < tab.length; i++) {
            if (tab[i] < minimum) {
                minimum = tab[i];
            }
        }
        return minimum;
    }

    /* méthode recherche : recherche un élément dans le tableau, 
       retourne son indice s'il est trouvé et -1 sinon */
    public int recherche(int e) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == e) {
                return i; // Élément trouvé, on retourne l'indice
            }
        }
        return -1; // Élément non trouvé après avoir parcouru tout le tableau
    }

    /* méthode affiche : affiche sur l'écran les éléments du tableau */
    public void affiche() {
        System.out.print("Contenu du tableau : [ ");
        for (int val : tab) {
            System.out.print(val + " ");
        }
        System.out.println("]");
    }
}
