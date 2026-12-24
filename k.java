// leetcode no 1539 
// Kth Missing Positive Number

import java.util.*;
public class k {

    public static int findkthmissing(int arr[],int k){
        int lo = 0, hi = arr.length -1;
        while (lo <= hi){
            int mid = lo + (hi-lo)/2;
            // if the number of missing element is less then k
            if(arr[mid] - mid-1 < k ){
                //move left 
                lo = mid +1;
            }
            //move right
            else hi = mid -1;
        }
        return lo + k;
    }
    public static void main(String args []){
        int arr [] = {2,3,4,7,11};
        int k = 5;
        int ans = findkthmissing(arr,k);
        System.out.println("the kth missing element is "+ ans );

    }
}