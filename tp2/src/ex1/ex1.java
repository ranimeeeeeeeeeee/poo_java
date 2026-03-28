package ex1;
import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float prix;
		int code;
		float newprix=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("entrez le prix : ");
		prix= sc.nextFloat();
		
		Scanner ac= new Scanner(System.in);
		System.out.println("entrez le code de promo : ");
		code= ac.nextInt();
		
		if (code==1) {newprix= 0.8f*prix;}
		else if (code==2) {newprix=0.5f*prix;}
		else if (code==3) {newprix=0.3f*prix;}
		else System.out.println("error");
		System.out.println("le nouveau prix "+newprix);	
	}
}
