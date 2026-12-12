//Given two integer arrays a[] and b[], 
// return an array containing all elements common to both arrays in sorted order.

import java.util.*;
public class comm {
    public static ArrayList <Integer> common(int a [], int b[]){
        //first we have to sort the given arr in asc order
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> ans = new ArrayList <>();

        int i =0,j=0;
        //  after creating a new arraylist and two int which we use as pointers
        //  we use while loop 
        
        while(i<a.length && j<b.length){
            if(a[i] == b[j]){
                ans.add(a[i]);
                i++;
            }
            else if (a[i]<b[j]){
                i++;
            }
            else if (a[i]>b[j]){
                j++;
            }
        }
        return ans;

    }
    public static void main (String args[]){
        int a [] = {3,6,1,7,9,8,2,2};
        int b [] = {9,7,3,4,9};
        System.out.print(common(a,b)+ "\n");
    }
}