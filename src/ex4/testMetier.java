package ex4;

public class testMetier{
	 public static void main (String [] args){
	personne [] personnes = new personne [4];
	personnes [0] = new personne ("Salah");
	personnes [1] = new forgeron ("Ali");
	personnes [2] = new menuisier ("Mohamed");
	personnes [3] = new forgeron ("Amor");
	for (int i=0; i < personnes.length;i++)
		personnes[i].affiche(); } }
