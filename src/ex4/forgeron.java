package ex4;

class forgeron extends personne {
    public forgeron(String nom) { super(nom); }
    @Override
    public void affiche() { System.out.println("Je suis " + nom + " le forgeron"); }
}
