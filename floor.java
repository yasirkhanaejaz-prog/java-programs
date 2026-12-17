// find the floor of the given arr
// leetcode 35

import java.util.*;
public class floor {
    public static int floorofarr(int arr[],int x){
        int lo = 0, hi = arr.length-1, index = -1;
        while (lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]==x){
                return mid;
            }
            else if(arr[mid]>x){
            hi = mid-1;
            }
            else {
                index = mid;
                lo = mid+1;
            }
        }
        return lo;
    }
    public static void main(String args[]){
        int arr[ ] = {1,2,8,10,10,12,19};
        int x =  5;
        int ans = floorofarr(arr,x);
        System.out.println("the index of the element is " + ans);
    }
}