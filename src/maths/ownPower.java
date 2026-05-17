package maths;
//Finding the a to the power b
public class ownPower {
    static void powerOfAtoB(int base,int power){
//        int base=2;
//        int power=4;
        int ans=1;
        while (power>0){
            if ((power&1)==1){
                ans*=base;
            }
            base*=base;
            power=power>>1;
        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
    }
}
