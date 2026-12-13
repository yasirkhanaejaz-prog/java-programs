// to find the kth smallest element in the given array
import java.util.*;

public class kth {

    public static int method(int a[], int k) {

        int n = a.length;

        for(int i = 0; i < k; i++) {

            int min = Integer.MAX_VALUE;
            int index = 0;

            for(int j = i; j < n; j++) {

                if(a[j] < min) {
                    min = a[j];
                    index = j;
                }
            }

            int temp = a[i];
            a[i] = a[index];
            a[index] = temp;
        }

        return a[k-1];
    }

    public static void main(String args[]) {

        int a[] = {2, 4, 5, 7, 6, 8};
        int k = 3;

        System.out.println(method(a, k));
    }
}
