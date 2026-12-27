// 3875. Construct Uniform Parity Array I
//You are given an array nums1 of n distinct integers.
//You want to construct another array nums2 of length n such that the elements in nums2 are either all odd or all even.
//For each index i, you must choose exactly one of the following (in any order):
//nums2[i] = nums1[i]
//nums2[i] = nums1[i] - nums1[j], for an index j != i
//Return true if it is possible to construct such an array, otherwise, return false.


import java.util.*;

public class l {

    public static boolean uniformArray(int[] nums1) {

        return true;

    }

    public static void main(String[] args) {

        int nums1[] = {1, 2, 3, 4};

        System.out.println(uniformArray(nums1));
    }
}
