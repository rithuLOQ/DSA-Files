package BigInteger;

import java.math.BigDecimal;

public class decimalMain {
    public static void main(String[] args) {
        //BigDecimal can't handle a result which has infinite number of values like 1/3
        //because the scale(which holds the information about where to place the decimal gets overflowed)
        //BigDecimal a=BigDecimal.valueOf(1);
        //BigDecimal b=BigDecimal.valueOf(3);
        //System.out.println(a.divide(b));

        BigDecimal a=BigDecimal.valueOf(1);
        BigDecimal b=BigDecimal.valueOf(3);
        System.out.println(a.subtract(b));

    }
}
