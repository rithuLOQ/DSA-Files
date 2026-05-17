package Lambda;

import java.util.ArrayList;

public class lambdaFunction {
    public static void main(String[] args) throws CloneNotSupportedException {
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            arr.add(i + 1);
        }
        //This is the lambda function
        arr.forEach((item) -> System.out.println((item * 2)));
        System.out.println();

        //Type
        Operation sum = (a, b) -> {
            return a + b;
        };

        //Another Type
        Operation product = (a, b) -> a * b;
        Operation diff = (a, b) -> a - b;

        lambdaFunction myCalc = new lambdaFunction();
        System.out.println(myCalc.operate(2, 3, diff));
        System.out.println();
        System.out.println(myCalc.operate(2, 3, sum));
        System.out.println();


//        lambda_func rithul=new lambda_func(18,65);
//        lambda_func twin=(lambda_func) rithul.clone();
//        System.out.println(twin.age);
    }
    //lambdaFunction mentions how to do
    private int operate(int a,int b,Operation op){
        return op.operation(a,b);
    }
}

//This is a Interface. defines what to do not how to do
interface Operation{
    int operation(int a,int b);
}