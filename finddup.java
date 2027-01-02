import java.util.*;
public class finddup {
    // approach 1 or brute force
    public static int duplicates(int arr []){

        int dup = arr[0];
        for(int i =0; i <= arr.length-1;i++){
            for (int j = i+1; j<= arr.length-1;j++){
                if( arr[i] == arr[j]){
                    dup = arr[i];
                    break;
                }
            }
        }
        return dup;
    }
    // approach 2
    public static int imposter(int arr[]){
        boolean flag[] = new boolean [arr.length+1];
        for(int i = 0; i<arr.length; i++ ){
             int ele = arr[i];
             if(flag [ele] == true){
                return ele;
             }
             else flag[ele] = true;
        }
        return -1;
        }

    // approach 3 - optimised or best approached
    public static int dup(int arr []){
        int n = arr.length-1;
        int sumofarr = 0;
        int sumofele = n*(n+1)/2;
        for(int i =0; i <arr.length; i++){
            sumofarr += arr[i];
        }
        return (sumofarr - sumofele);

    }
    
    public static void main (String args[]){
        int arr [] = { 1,2,3,4,5,6,7,3,8};
        int ans = duplicates(arr);
        int secapp = imposter(arr);
        int op = dup(arr);
        System.out.println("the duplicate element in the given arr is :- " + ans );
        System.out.println("the duplicate element in the given arr is :- " + secapp );
        System.out.println("the duplicate element in the given arr is :- " + op );

    }
}

