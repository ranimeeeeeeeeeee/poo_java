package ex6;

import java.util.Scanner;

public class ChaineEstPalindrome {
    // Attribut privé
    private String str;

    // Constructeur pour initialiser l'attribut str
    public ChaineEstPalindrome(String s) {
        this.str = s;
    }

    // a. Méthode Inverse : renvoie l'inverse de la chaîne str
    public String inverse() {
        String chaineInversee = "";
        // On parcourt la chaîne de la fin vers le début
        for (int i = str.length() - 1; i >= 0; i--) {
            chaineInversee += str.charAt(i);
        }
        return chaineInversee;
    }

    // b. Méthode estPalindrome : vérifie si str est un palindrome
    public boolean estPalindrome() {
        // Un mot est palindrome s'il est identique à son inverse
        // On utilise equalsIgnoreCase pour ignorer les majuscules (ex: Radar)
        return str.equalsIgnoreCase(inverse());
    }

    // --- Méthode Main (équivalent à EssaiChaineEstPalindrome) ---
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez une chaîne de caractères : ");
        String saisie = sc.nextLine();

        // Création de l'objet avec la chaîne saisie
        ChaineEstPalindrome monObjet = new ChaineEstPalindrome(saisie);

        // Test de la méthode inverse
        System.out.println("L'inverse de '" + saisie + "' est : " + monObjet.inverse());

        // Test de la méthode estPalindrome
        if (monObjet.estPalindrome()) {
            System.out.println("Résultat : Oui, c'est un palindrome !");
        } else {
            System.out.println("Résultat : Non, ce n'est pas un palindrome.");
        }
        
        sc.close();
    }
}
