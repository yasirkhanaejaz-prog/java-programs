// selection sort 
import java.util.*;
public class selection {
    public static void sort(int arr []){
        int n = arr.length;
        for(int i = 0; i<n; i++){
            int min = Integer.MAX_VALUE;
            int index = 0;
            for(int j = i; j<n; j++){
                if(arr[j] < min){
                    min = arr[j];
                    index = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
    }
    public static void main(String args[]){
        int arr [] = {2,4,1,56,7,6};
        sort(arr);
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}