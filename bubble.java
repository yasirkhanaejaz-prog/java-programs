//bubble sort
import java.util.*;
public class bubble {
    public static void bs( int arr []){
        int n = arr.length;
        
        for(int i = 0; i<n-1; i++){
            for(int j =0; j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

// lil bit optimized approach

    public static void sort(int arr []){
        int n = arr.length;
        for(int i =0; i <n-1; i++){
        int swap = 0;
            for(int j =0; j<n-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap ++;
                }

            }
            if(swap == 0){
                break;
            }
        }
    }
    // in descending order

    public static void reverse(int arr []){
        int n = arr.length;
        for(int i = 0; i < n-1-i; i++){
            int swap =0;
            for(int j = 0; j < n-1 ; j++){
                if (arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap ++;
                }
            }
            if (swap == 0 ){
                break;
            }
        }
    }
    public static void main (String args []){
        int arr [] = { 4,2,0,-1,7,3,6,8};
        int nums [] = { 4,2,0,-1,7,3,6,8};

       bs(arr);
        for(int ele : arr){
            System.out.print(ele + " ");
        }
        System.out.println();
       sort(nums);
         for(int a : nums){
            System.out.print(a + " ");
        }
        System.out.println();
        reverse(nums);
         for(int a : nums){
            System.out.print(a + " ");
        }
    }
}

