package Patterns;

public class fullSquare {
    public static void fullyFilled(){
        for (int i=0;i<5;i++){
            for (int j=0;j<5;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void ascendingStars(){
        for (int i=1;i<=5;i++){
            for (int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void ascendingNums(){
        for (int i=1;i<=5;i++){
            for (int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void descendingStars(){
        for (int i=5;i>=1;i--){
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void descendingStarsM2(int n){
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i+1 ;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void descendingNums(int n){
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i+1 ;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void reverseAscending(int num){

        for (int i=1;i<=num;i++){
            int stars=i;
            for (int j=1;j<=num;j++){
                if (num-stars<j){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void reverseDescending(int num){

        for (int i=1;i<=num;i++){
            int stars=i;
            for (int j=1;j<=num;j++){
                if (num-stars<j){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void playbutton2(int n){
        for (int row=1;row<=2*n;row++){
            int totalCols= row<=n? row:(2*n)-row;
                for (int col=1;col<=totalCols;col++){
                    System.out.print("* ");
                }
             System.out.println();
        }
    }
    public static void triangle(int n){
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for (int k=1;k<=(i*2-1);k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void triangleOpp(int n){
        for (int i=1;i<=n;i++){
            for (int j=1;j<=(i*2)-1;j++){
                System.out.print(" ");
            }
            for (int k=1;k<=(2*n)-i-k;k++){
                System.out.print("*");
            }
            for (int j=1;j<=(i*2)-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void diamond(int n){
        for (int row=1;row<=2*n;row++){

        }
    }
    public static void main(String[] args) {
        //triangle(5);
        triangleOpp(5);
    }
}
