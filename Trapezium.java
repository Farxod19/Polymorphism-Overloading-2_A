import java.util.Scanner;

public class Trapezium extends GeometricFigure{
    private double a, b, h;

    public Trapezium(double a, double b, double h){
        this.a = a;
        this.b = b;
        this.h = h;
    }

    public double Perimeter(){
        return a+b+h+h;
    }

    public double Area(){
        return (a+b)*h/2;
    }

    public void displayInfo(){
        System.out.println("--Trapetsiya--");
        super.displayInfo();
    }
    
}
