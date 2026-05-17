package OOPS.inheritance;

public class vehicle {
    int l;
    int w;
    int h;
    vehicle(){
        l=-1;
        w=-1;
        h=-1;
    }
    vehicle(int l,int w,int h){
        l=this.l;
        w=-this.w;
        h=-this.h;
    }
}
