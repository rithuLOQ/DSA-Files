package Leetcode;
//https://leetcode.com/problems/add-digits/description/?envType=problem-list-v2&envId=d515v6rd
public class addingDigits {
    public static int addDigits(int num) {
        // 'n' acts as our running total. We initialize it with the input number.
        int n = num;

        // OUTER LOOP: Keep repeating the process as long as 'n' has 2 or more digits.
        // Once 'n' becomes less than 10 (0-9), we have found our single-digit answer! 🎯
        while (n >= 10) {

            // 'temp' will store the sum of the digits for the current iteration.
            int temp = 0;

            // INNER LOOP: Extract and sum every individual digit of the current 'n'.
            while (n > 0) {
                // 1. Get the last digit of 'n' using the modulo operator (%)
                //    Example: 38 % 10 = 8
                temp += n % 10;

                // 2. Remove the last digit from 'n' using integer division (/)
                //    Example: 38 / 10 = 3
                n /= 10;
            }

            // Update 'n' with the sum of its digits for the next round of checks.
            // Example: If 'temp' became 11, 'n' becomes 11, and the outer loop runs again.
            n = temp;
        }

        // Return the final single-digit result
        return n;
    }

    public static void main(String[] args) {
        int n=38;
        System.out.println(addDigits(n));
    }
}
