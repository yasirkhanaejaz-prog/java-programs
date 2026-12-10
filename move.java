// leetcode 283
import java.util.*;
public class move {
    public static void movezeros(int arr[]){
        int n = arr.length;
        int j = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] != 0){
                if( i!=j){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
                    j++;
            }
        }

    }
    public static void main(String args[]){
    int arr [] = {2,0,4,5,6,0,7,1,0,6,0};
    movezeros(arr);
    for(int ele : arr){
        System.out.print(ele + " ");
    }
    }
}