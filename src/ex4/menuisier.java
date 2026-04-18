package ex4;

class menuisier extends personne {
    public menuisier(String nom) { super(nom); }
    @Override
    public void affiche() { System.out.println("Je suis " + nom + " le menuisier"); }
}
