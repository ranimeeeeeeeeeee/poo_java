package ex5;



public class figure {
    private double x; 
    private double y; 

    public figure() { 
        this.x = 0.0;
        this.y = 0.0;
    }

    public void affiche() { 
        System.out.println("Position : (" + x + ", " + y + ")");
    }

    public double getX() { return x; } 
    public double getY() { return y; } 

    public void setCentre(double x, double y) { 
        this.x = x;
        this.y = y;
    }

    public double surface() { return 0.0; }
}