package ex3;

public class avion extends vehicule {
    private String type; 
    private int heuresVol; 

    public avion(String marque, int date, double prix, String type, int heures) {
        super(marque, date, prix);
        this.type = type;
        this.heuresVol = heures;
    }

    @Override
    public void affiche() {
        super.affiche();
        System.out.println("Type : " + type + " | Heures de vol : " + heuresVol);
    }
 
    public void calculePrix() {
        double val;
        if (type.equals("réaction")) {
            val = (int)(heuresVol / 1000) * 0.10;
        } else {
            val= (int)(heuresVol / 100) * 0.10;
        }
        this.prixCourant = Math.max(0, prixAchat * (1 - val));
    }
}