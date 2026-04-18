package ex3;

public class gestionVehicule {
	    public static void main(String[] args) {
	        // Création du garage (3 voitures)
	        voiture[] garage = new voiture[3];
	        garage[0] = new voiture("Renault", 2020, 40000, 1.5, 5, 110, 25000);
	        garage[1] = new voiture("Ferrari", 2022, 250000, 4.0, 3, 600, 5000);
	        garage[2] = new voiture("Peugeot", 2018, 20000, 1.2, 5, 82, 120000);

	        // Création du hangar (2 avions)
	        avion[] hangar = new avion[2];
	        hangar[0] = new avion("Boeing", 2015, 1000000, "réaction", 5500);
	        hangar[1] = new avion("Cessna", 2010, 150000, "hélices", 350);

	        // Calcul et affichage pour les voitures
	        System.out.println("=== ÉTAT DU GARAGE ===");
	        for (voiture v : garage) {
	            v.calculePrix();
	            v.affiche();
	            v.concatenation();
	
	        }

	        // Calcul et affichage pour les avions
	        System.out.println("\n=== ÉTAT DU HANGAR ===");
	        for (avion a : hangar) {
	            a.calculePrix();
	            a.affiche();

	        }
	    }
	}