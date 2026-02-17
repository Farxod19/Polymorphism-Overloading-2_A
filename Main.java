import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.println("Uchburchakni tomonlarini kiriting");

        System.out.print("a = "); double uA = few.nextDouble();
        System.out.print("b = "); double uB = few.nextDouble();
        System.out.print("c = "); double uC = few.nextDouble();

        Triangle uchburchak = new Triangle(uA, uB, uC);
        uchburchak.displayInfo();

        System.out.println("Trapetsiya tomonlarini kiriting");
        
        System.out.print("a = "); double tA = few.nextDouble();
        System.out.print("b = "); double tB = few.nextDouble();
        System.out.print("balantligi: "); double tH = few.nextDouble();

        Trapezium trapetsiya = new Trapezium(tA, tB, tH);
        trapetsiya.displayInfo();

        System.out.println("Tog'ri tortburchak tomonlarini kiriting");

        System.out.print("a = "); double rA = few.nextDouble();
        System.out.print("b = "); double rB = few.nextDouble();

        Rectangle tort = new Rectangle(rA, rB);
        tort.displayInfo();
        


    }
}
