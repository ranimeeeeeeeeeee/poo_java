package ex3;

public class rectangle {
	private int x;
	private int y;
	public rectangle(int x,int y) {
		this.x=x;
		this.y=y;}
	public int perimetre() {
		return(2*(x+y));}
	public int surface () {
		return(x*y);}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		rectangle r=new rectangle(10,2);
		System.out.println("perimetre= "+r.perimetre());
		System.out.println("surface= "+r.surface());}

	

}
