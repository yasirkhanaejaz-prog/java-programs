//leetcode - 69

 //brute force
 import java.util.*;
 public class sqr {
    public static int sqrt(int x ){
        int root = 0;
        for(int i = 1; i<=x; i++){
            if(i*i>x){
                break;
            }
            root = i;
        }
        return root;

    }
        // optimized 

    public static int opt(int x ) {
        int lo =0, hi = x;
        while (lo <= hi){
            int mid = (lo+hi)/2;
            if(mid == x ){

            return mid;
            }
            else if(mid*mid >x ){
                hi = mid -1;
            }
            else lo = mid+1;
        }
        return hi;
    }
    public static void main(String args[]){
        int x = 8;
        System.out.println(sqrt(x));
    }
 }