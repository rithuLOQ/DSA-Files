package OOPS.inheritance.shapes;

public class circle extends Shapes{
    public static void area(){
        System.out.println("Circle");
    }


    public circle(int sides) {
        super(sides);
    }
}
