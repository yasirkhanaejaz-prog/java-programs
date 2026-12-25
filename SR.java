// leet code no - 33
import java.util.*;
public class SR {
    public static int search(int[] arr, int target) {
        int lo = 0, hi = arr.length-1;
        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid] == target) return mid;
            else if( arr[lo] <= arr[mid]){ // left sorted array
                if (arr[lo] <= target && target < arr[mid]){
                    hi = mid - 1;
                }
                else lo = mid +1;
            }
            // right sorted array
            else{
                if (arr[mid]<target && target <= arr[hi]){
                    lo = mid + 1;
                }
                else hi = mid -1;
            }
        }
        return -1;
    }
    public static void main (String args []){
        int arr [] = {4,5,6,7,0,1,2};
        int target = 0;
        int ans = search(arr,target);
        if( ans == -1 ){
            System.out.println("target not found in the given array");
        }
        else  System.out.println(ans);
    }
}