package maths;

public class basic_maths {
    public static boolean oddoreven(int n){
        //the last digit (number in the place is 2^0) of any number in binary, if that is 0 then it is even and if 1 then it is odd.
        if ((n & 1)==1){
            return true;
        }
        else {
            return false;
        }
    }
   public static int replaceBit(int n,int k){
        //https://www.geeksforgeeks.org/problems/replace-the-bit3212/1
      String num=Integer.toBinaryString(n);
      if (num.length()<k){
          return n;
      }
      int replace=num.length()-k+1;
      int k1=~(1<<(replace-1));
      int num1 = n & k1;
      return num1;
    }
    public static int singleNumber(int[] arr){
        //Here we are using XOR operation here because in xor, xoring the same number results in 0 and different number is 1
        //So the repeated number gets canceled and the number which is alone will be the remaining
        int unique=0;
        for (int i:arr){
            unique^=i;
        }
        return unique;
    }
    public static void main(String[] args) {
        int[] arr={2,3,4,5,2,3,4};
        //System.out.println(oddoreven(6));
        //System.out.print(singleNumber(arr));
//        String num=Integer.toBinaryString(6);
//        System.out.println(num.length()<4);
        System.out.println(replaceBit(13,2));
        System.out.println(~(1<<(5-1)));
    }
}
