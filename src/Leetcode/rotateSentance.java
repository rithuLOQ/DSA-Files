package Leetcode;

public class rotateSentance {
    public static void reverseWords(String s) {
        int i=s.length()-1;
        int start=0;
        int end=0;
        while (i>=0){
            if (s.charAt(i)!=' '){
                end=i;
                break;
            }
            i--;
        }

        int j=end;
        while (j>=0){
            if (s.charAt(j)==' '){
                start=j+1;
                break;
            }
            j--;
        }

        i=0;
        int suffixStart=0;
        while (i<start){
            if (s.charAt(i)!=' '){
                suffixStart=i;
                break;
            }
            i++;
        }
        String prefix=s.substring(start,end+1);
        String suffix=s.substring(suffixStart,start);
        System.out.println(prefix+" "+suffix);
        System.out.println(start + " " + end);
    }

    public static void main(String[] args) {
        reverseWords("  hello world  ");
    }
}
