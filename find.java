
// 540. Single Element in a Sorted Array

import java.util.*;
public class find {

        // approach one

    public static int findOnce(int arr[]) {
        int n = arr.length;
        if(n == 1) return arr[0];
        if(arr[0] != arr[1]) return arr[0];
        if(arr[n-1] != arr[n-2]) return arr[n-1];
        int lo = 1, hi = n-2;

        while(lo <= hi) {
          int mid = lo + (hi-lo)/2;

            // check if mid is the single element
            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]) {
                return arr[mid];
            }
            // check which side contains the single element
            if(arr[mid] == arr[mid-1]) {
                if((mid-lo) % 2 == 0) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            else {
                if((mid-lo) % 2 == 0) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }

        return -1;
    }

    // approach second

    public static int singleanddouble(int arr[]){
        int lo = 0, hi = arr.length-1;
        while(lo < hi ){
            int mid = lo + (hi-lo)/2;
            if(mid%2 == 1){
                mid --;
            }
            if(arr[mid]== arr[mid+1]){
                lo = mid +2;

            }
            else hi = mid;
        }
        return arr[lo];
    }

    public static void main(String args[]) {

        int arr[] = {1,1,2,3,3,4,4,8,8};

        System.out.println(findOnce(arr));
        System.out.println(singleanddouble(arr));

    }
}
