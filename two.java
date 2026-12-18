
import java.util.*;

public class two {

    public static boolean solution(int arr[], int target) {

        int n = arr.length;
        int i = 0;
        int j = n - 1;

        while(i < j) {

            if(arr[i] + arr[j] == target) {
                return true;
            }

            else if(arr[i] + arr[j] < target) {
                i++;
            }

            else {
                j--;
            }
        }

        return false;
    }

    public static void main(String args[]) {

        int arr[] = {2,4,5,6,7,8};
        int target = 9;

        boolean result = solution(arr, target);

        if(result) {
            System.out.println("Pair found");
        }
        else {
            System.out.println("Pair not found");
        }
    }
}
