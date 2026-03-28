package ex2;
import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int jour;
		Scanner sc=new Scanner(System.in);
		System.out.println("entrez le jour : ");
		jour=sc.nextInt();
		switch(jour) {
		case 2:System.out.println("lundi");break;
		case 3:System.out.println("mardi");break;
		case 4:System.out.println("mercredi");break;
		case 5:System.out.println("jeudi");break;
		case 6:System.out.println("bendredi");break;
		case 7:System.out.println("samedi");break;
		default:System.out.println("dimanche");break;}}}


