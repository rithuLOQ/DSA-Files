package DesignPatterns;

public class Singleton {
    int n;
    private Singleton(){
        n=18;
    }
    
    public void print(){
        new Singleton();
        System.out.println(n);
    }

    public static void main(String[] args) {
        ;
        
    }
}
