package ex2;

public class personne {
    private String nom, prenom, sexe;
    private int age;

    // Constructeur par défaut (John Doe)
    public personne() {
        this.nom = "Doe";
        this.prenom = "John";
        this.age = 30;
        this.sexe = "homme";
    }

    // Constructeur paramétré
    public personne(String nom, String prenom, int age, String sexe) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.sexe = sexe;
    }

    // Getters
    public String getNom() { return nom; }
    public int getAge() { return age; }

    // Comparaison du nom de famille
    public boolean sameLastName(personne p) {
        return this.nom.equalsIgnoreCase(p.getNom());
    }

    // Retourne la personne la plus âgée
    public personne oldest(personne p) {
        return (this.age >= p.getAge()) ? this : p;
    }

    public static void main(String[] args) {
        personne p1 = new personne(); 
        personne p2 = new personne("Dep", "Jack", 70, "homme"); 

        System.out.println("Noms identiques ? " + p1.sameLastName(p2)); 
        System.out.println("Le plus âgé est : " + p1.oldest(p2).getNom());
    }
}
