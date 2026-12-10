// leetcode 66
import java.util.*;
public class addone {
    public static int plusone(int digits[]){
        for(int i =digits.length-1; i>=0; i--){
            if (digits[i] <9){
                digits[i]++;
                return digits;
                
            }
            digits[i] =0;
        }
        digits [0] = new int [digits.length+1];
        return digits;
    }
    public static void main(String args[]){
        int digits[] = { 2,3,4,5};
       int ans = plusone(digits);
       System.out.println(ans);
    }
}