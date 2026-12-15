//
import java.util.*;
public class occ {
    public static ArrayList<Integer> occurance(int arr[], int target){
        ArrayList<Integer> ans = new ArrayList<>();

        // first occurance index

        int lo=0, hi=arr.length-1,index=-1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]>target) hi = mid -1;
            else if(arr[mid]<target) lo = mid+1;
            else {
                index = mid;
                hi = mid -1;
            }
        }
        ans.add(index);

        // last occurance index
        lo=0;
         hi=arr.length-1;
         index=-1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]>target) hi = mid -1;
            else if(arr[mid]<target) lo = mid+1;
            else {
                index = mid;
                lo = mid +1;
            }
        }
        ans.add(index);
    return ans;
    }
    public static void main (String args[]){
        int arr[] = {2,3,4,5,5,5,5,5,5,7,8,9,10,34};
        int target = 5;
        System.out.print(occurance(arr,target));

    }
}