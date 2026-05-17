package Recursion;

public class patterns {
    //****
    //***
    //**
    //*
    static void triangle(int r,int c){
        if (r==0){
            return;
        }
        if (r>c){
            System.out.print("*");
            triangle(r,c+1);
        }
        else{
            System.out.println();
            triangle(r-1,0);
        }
    }
    //*
    //**
    //***
    //****
    static void triangle1(int r,int c){
        if (r==0){
            return;
        }
        if (r>c){
            triangle1(r,c+1);
            System.out.print("*");
        }
        else {
            triangle1(r-1,0);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        triangle1(4,0);
    }
}
