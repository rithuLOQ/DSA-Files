package OOPS.inheritance;

public class car extends vehicle{
    public int wheels;
    car(int wheels){
        wheels=this.wheels;
    }
    car(int l,int w,int h,int wheels){
        super(l,w,h);
        wheels=this.wheels;
    }
}
