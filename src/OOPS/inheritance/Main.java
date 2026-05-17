package OOPS.inheritance;

public class Main {
    public static void main(String[] args) {
        vehicle notLorry=new car(4);
        System.out.println(notLorry.l);

        //Here the type of reference variable matters not the type of the object
        vehicle notCar=new car(5);
        //Even this shows the error. because wheels present in car class which is the type of object
//      System.out.println(notCar.wheels);


        // there are many variables in both parent and child classes
        // you are given access to variables that are in the ref type i.e. car
        // hence, you should have access to wheels variable(but that is in car but the object type is vehicle the parent class which has no idea about child classess and its variable and functions)
        // this also means, that the ones you are trying to access the variables of child. then it should be initialised
        // but here, when the obj itself is of type parent class, how will you call the constructor
        //this is why the error
        //car Aria=new vehicle();

    }
}
