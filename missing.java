// leetcode 268
import java.util.*;
public class missing {
    public static int misarr(int arr []){
        //arr ke length find karenge - arr me total n element honge 1 missing hai so
        int n = arr.length+1;
        int arrsum = 0;
        int sum = n*(n+1)/2;

        for(int ele : arr){
            arrsum += ele;

        }
            return (sum - arrsum);

    }
    public static void main(String args[]){
        int arr[] = {3,4,2,7,5,6};
        int misselement = misarr(arr);
        System.out.println("missing element is :- " + misselement);
        
    }
}
