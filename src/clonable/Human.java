package clonable;
//If clonable is not implemented then it throws CloneNotSupportedException exception
public class Human implements Cloneable{
    int age;
    String name;
    int[] arr;

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
        this.arr=new int[]{1,2,3,4,5};
    }

    public Human(Human other) {
            this.age = other.age;
            this.name = other.name;
            this.arr= other.arr;
    }
    //This is used to clone the object
    public Object clone() throws CloneNotSupportedException{
        //Shallow copy
        return super.clone();
    }
}