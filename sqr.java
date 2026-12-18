//leetcode - 69
 
 import java.util.*;
 public class sqr {
    public static int sqrt(int x ){
        int root = 0;
        for(int i = 1; i<=x; i++){
            if(i*i>x){
                break;
            }
            root = i;
        }
        return root;
    }
    public static void main(String args[]){
        int x = 8;
        System.out.println(sqrt(x));
    }
 }