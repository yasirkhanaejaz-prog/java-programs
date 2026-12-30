// COUNTING SORT 
import java.util.*;
public class count {
    public static void counting(int arr[]){
    // find the largest
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++){
            largest = Math.max(largest,arr[i]);
        }
        // create new arr 
        int count [] = new int[largest+1];
        for(int i = 0; i<arr.length; i++){
            count[arr[i]]++;
        }
         
         int j =0;
         for(int i = 0; i<count.length; i++){

            while(count[i]>0){
                arr[j] = i;
                j++;
                count[i]--;
            }
         }
    }

    public static void main(String args[]){
        int arr [] = {2,1,3,1,6,4,7,5};
        counting(arr);
        for(int ele : arr){

        System.out.print(ele + " ");
        }

    }
}
