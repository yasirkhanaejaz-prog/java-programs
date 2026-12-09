//leetcode 1752
//Given an array nums,return true if the array was 
// originally sorted in non-decreasing order,
//  then rotated some number of positions (including zero).
//  Otherwise, return false.

import java.util.*;
public class leet {
    public static boolean check(int nums []){
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++){
            if(nums[i] > nums[(i+1)%n]){
                count ++;
            }
        }
        return count <= 1;
    }
    public static void main(String args[]){
        int a [] = {3,4,5,1,2};
        int b [] = {2,1,3,4};
        int c [] = {1,2,3};
        
        System.out.println(check(a));
        System.out.println(check(b));
        System.out.println(check(c));


    }
}