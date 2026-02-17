import java.util.Scanner;

public class Triangle extends GeometricFigure{
    private double a, b, c;

    public Triangle(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double Perimeter(){
        return a+b+c;
    }

    public double Area(){
        double p = a+b+c;
        return Math.sqrt( p * (p-a) * (p-b) * (p-c) );
    }

    public void displayInfo(){
        System.out.println("--Uchburchak--");
        super.displayInfo();
    }
    
}
