// leetcode - 852
//peak index in a mountain array

import java.util.*;
public class mount {
    public static int peak(int arr[]){
        int n = arr.length,lo = 1,hi = n-2;
        while(lo <= hi){
         int mid = (lo+hi)/2;
         if(arr[mid]>arr[mid+1]){
            hi = mid-1;
         }
         else{
            lo = mid+1;
         }

        }
        return lo;

    }
    public static void main(String args[]){
        int arr [] = {0,10,5,2};
        int ans = peak(arr);
        int ele = arr[ans];
        System.out.println("the peak element is " + ele +" at index "+ ans);
    }
}

