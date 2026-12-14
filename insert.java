//insertion sort
import java.util.*;
public class insert {
    public static void insertion(int arr[]){
        int n =arr.length;
        for(int i =0;i<n; i++ ){
            int j =i;
            while(j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }
    public static void main(String args[]){
        int arr [] = { 2,1,9,4,8,5,7,6};
        insertion(arr);
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}