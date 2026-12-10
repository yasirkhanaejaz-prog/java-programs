// merge two arrays
import java.util.*;

public class mtr { 
    public static void merge (int a[], int b[], int c[]){
        int i =0, j =0, k =0;
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                c[k] =a[i];
                i++;
                k++;
            }
            else{
                c[k] = b[j];
                j++;
                k++;

            }
        }
        while(i<a.length){
            c[k] = a[i];
             k++;
             i++;
        }
        while(j<b.length){
            c[k] = b[j];
            k++;
            j++;

        }
    }
        
    public static void main (String args[]){
    int a [] = {1,3,5,7,9};
    int b [] = {2,4,6,8,10};
    int c [] = new int[a.length + b.length];
    
    merge(a,b,c);

    for(int val : c){
        System.out.print(val + " ");
    }
    }
}
