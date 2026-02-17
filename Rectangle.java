import java.util.Scanner;

public class Rectangle extends GeometricFigure{
    private double a, b;

    public Rectangle(double a, double b){
        this.a = a;
        this.b = b;
    }

    public double Perimeter(){
        return (a+b)*2;
    }

    public double Area(){
        return a*b;
    }

    public void displayInfo(){
        System.out.println("--Tog'ri tortburchak--");
        super.displayInfo();
    }

}
