package Leetcode;
//https://leetcode.com/problems/divide-two-integers/submissions/2086821382/
public class divideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long count = 0;
        if (dividend == 0 || divisor == 0){
            return (int) count;
        }
        int UPPER_LIMIT = Integer.MAX_VALUE;
        int LOWER_LIMIT = Integer.MIN_VALUE;

        boolean isNeg = false;
        if ((dividend > 0 && divisor < 0) || (dividend < 0 && divisor > 0)){
            isNeg = true;
        }

        long longDividend = Math.abs((long) dividend);
        long longDivisor = Math.abs((long) divisor);

        while (longDividend >= longDivisor){
            long temp = longDivisor;
            long multiple = 1;
            while (temp + temp <= longDividend){
                temp = temp + temp;
                multiple = multiple + multiple;
            }
            longDividend = longDividend - temp;
            count = count + multiple;
        }
        count = isNeg ? -count : count;
        count = count > UPPER_LIMIT ? UPPER_LIMIT : count < LOWER_LIMIT ? LOWER_LIMIT : count;
        return (int) count;
    }
}

/* Actual code. the above code is to ignore all the errors like edge case error
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long count = 0;
        if (dividend == 0 || divisor == 0){
            return (int) count;
        }
        int UPPER_LIMIT = Integer.MAX_VALUE;
        int LOWER_LIMIT = Integer.MIN_VALUE;

        boolean isNeg = false;
        if ((dividend > 0 && divisor < 0) || (dividend < 0 && divisor > 0)){
            isNeg = true;
        }

        dividend = Math.abs(dividend);
        divisor = Math.abs(divisor);
        while (dividend > divisor){
            int temp = divisor;
            int multiple = 1;
            while (temp + temp <= dividend){
                temp = temp + temp;
                multiple = multiple + multiple;
            }
            dividend = dividend - temp;
            count = count + multiple;
        }
        count = isNeg ? -count : count;
        count = count > UPPER_LIMIT ? UPPER_LIMIT : count < LOWER_LIMIT ? LOWER_LIMIT : count;
        return count;
*/
