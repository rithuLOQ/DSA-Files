package BigInteger;

import Trees.BinarySearchTree;

import java.math.BigInteger;

public class factorial {
    public static BigInteger fact(int val){
        BigInteger a=new BigInteger("1");
        for (int i = 2; i < val; i++) {
            a=a.multiply(BigInteger.valueOf(i));
        }
        return a;
    }
}
