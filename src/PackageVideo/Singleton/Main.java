package PackageVideo.Singleton;
//The moto is to create only one object of a class
public class Main {
    public static void main(String[] args) {
        //This shows error because the singleTon() constructor is private
        //singleTon a1=new singleTon();
        //The a1 create the object the remaining two will point to the same object
        singleTon a1= singleTon.getInstance();
        singleTon a2=singleTon.getInstance();
        singleTon a3=singleTon.getInstance();
        //Where you can see all pointing to one object
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
    }
}
