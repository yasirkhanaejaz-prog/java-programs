//binary search in given array in desencding order

import java.util.*;
public class bd {
    public static int binarysearch(int arr[], int target){
        int low = 0;
        int high = arr.length-1;
        int index = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]>target){
                low = mid+1;
            }
            else if(arr[mid]<target){
                high = mid-1;
            }
            else {
                index =mid;
                high = mid -1;
        return index;

            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {36,12,9,7,5,6,3,2,1};
        int target = 9;
        int ans = binarysearch(arr,target);
        if (ans == -1){
            System.out.println("target not found");
        }
        else System.out.println("target found "+ target + " at index" + ans);
    }
}
