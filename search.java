// search and element in a rotated sorted array

import java.util.*;
public class search {
    public static int rotatedsorted(int arr [], int target){
       int lo = 0, hi = arr.length-1;
       while(lo<= hi){
        int mid = lo + (hi-lo)/2;
        if (arr[mid] == target) return mid;
        else if(arr[lo] <= arr[mid]){ //left sorted array
            if(arr[lo]<= target && target<arr[mid]){
                hi = mid -1;
            }
            else lo = mid + 1;
        }
        //right sorted array
        else {
        if (arr[mid]<target && arr[hi]<target){
            lo = mid +1;
        }
        else hi = mid -1;

        }
       }
       return -1;
    }
    public static void main (String args []){
        int arr [] = {4,5,6,7,8,9,10,1,2};
        int target = 9;
        int ans = rotatedsorted(arr,target);
        if( ans == -1 ){
            System.out.println("target not found in the given array");
        }
        else  System.out.println(ans);

    }
}
