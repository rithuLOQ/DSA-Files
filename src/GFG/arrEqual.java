package GFG;

public class arrEqual {
    public static boolean checkEqual(int[] a, int[] b) {
        // code here
        boolean result=false;
        for (int i=0;i<a.length;i++){
            for (int j=0;j<b.length;i++){
                if (a[i]==b[j]){
                    result=true;
                }
                
            }
        }
        return result;
    }

    public static void main(String[] args) {

    }
}
