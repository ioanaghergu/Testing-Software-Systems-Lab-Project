package org.market.tss_lab;

public class TssLabApplication {

    public static Integer computeSum(String n){
        int sum = 0;

        for(int i = 0; i < n.length(); i++) {
            sum += Character.getNumericValue(n.charAt(i));
        }

        return sum;
    }
    public static String checkNumber(Long n) {
        if(n < 10 || n > 999999) {
            return "Numarul este invalid";
        }
        else {
            String s = String.valueOf(n);
            int length = s.length();

            Integer firstHalfSum = computeSum(s.substring(0, length / 2));
            Integer secondHalfSum = computeSum(s.substring(length / 2 , length));

            if(length % 2 == 0 && firstHalfSum.equals(secondHalfSum)) {
                return firstHalfSum.toString();
            }
            else {
                return "Numarul nu este in echilibru";
            }
        }
    }
}



