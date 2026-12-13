package Leetcode;
//https://leetcode.com/problems/defanging-an-ip-address/description/
public class ipAddress {
    public static String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }

    public static void main(String[] args) {
        System.out.println(defangIPaddr("255.100.50.0"));
    }
}
