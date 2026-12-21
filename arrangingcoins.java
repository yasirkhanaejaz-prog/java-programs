// abhi push nhi kiya
// leetcode 441
// arranging coins in staircase 

import java.util.*;
public class arrangingcoins {   

    public static int arrange(int n){
        int lo = 0, hi = n;
            while (lo <= hi){
            long mid = lo + (hi-lo)/2;
            long coinsneeded = mid * (mid+1)/2;
                if(coinsneeded <= n){
                lo = (int)mid + 1;
            }
                else {
                hi = (int)mid - 1;
            }
        }
        return (int) lo -1;
    }
    public static void main(String args[]){
        int n = 8;
        System.out.println(arrange(n));
    }
}