package OOPS.inheritance.shapes;

public class Main {
    public static void main(String[] args) {
        Shapes shapes=new circle(2);
        circle circle=new circle(2);
        //In static the child method cannot be override. Even though the object of reference variable is child type
        shapes.area();
        circle.area();

        rectangle Rectangle=new rectangle(5);
        System.out.println(Rectangle.sides);
        System.out.println(circle.sides);
    }
}
