package ex5;

import java.util.Scanner;
import java.util.Random;

public class jeux {
    // Attribut : le tableau de 10 entiers
    private int[] tableau = new int[10];

    // Méthode 1 : Remplir le tableau avec des nombres aléatoires (entre 0 et 20)
    public void remplir() {
        Random rand = new Random();
        for (int i = 0; i < tableau.length; i++) {
            tableau[i] = rand.nextInt(21); // Génère un nombre entre 0 et 20
        }
        System.out.println("--- Le jeu est prêt ! 10 nombres secrets ont été générés. ---");
    }

    // Méthode 2 : Saisir un entier et vérifier s'il est dans le tableau
    public void verifier() {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Entrez un nombre (entre 0 et 20) pour tenter votre chance : ");
        int essai = sc.nextInt();

        boolean gagne = false;

        // On parcourt le tableau pour comparer l'essai avec chaque élément
        for (int i = 0; i < tableau.length; i++) {
            if (tableau[i] == essai) {
                gagne = true;
                break; // On a trouvé, on arrête de chercher
            }
        }

        // Affichage du verdict
        if (gagne) {
            System.out.println("Félicitations ! Vous avez gagné.");
        } else {
            System.out.println("Dommage... Vous avez perdu.");
        }
        
        // Petit bonus pour vérifier le tableau à la fin
        System.out.print("Les nombres étaient : ");
        for (int n : tableau) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // La méthode MAIN : Point de départ du programme
    public static void main(String[] args) {
        // 1. On crée l'objet jeu
        jeux monJeu = new jeux();

        // 2. On appelle les méthodes dans l'ordre
        monJeu.remplir();
        monJeu.verifier();
    }
}