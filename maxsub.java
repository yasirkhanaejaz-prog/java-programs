// leetcode 53
import java.util.*;
public class maxsub {
    public static int maxsubarr(int nums[]){
        int max = nums[0];
        int currsum = nums[0];

        for(int i = 1; i<=nums.length-1;i++){
            currsum = Math.max(nums[i],(nums[i] + currsum));
            max = Math.max(currsum,max);
        }
        return max;
    }
    public static void main(String args[]){
        int [] nums = { 2,3,-4,5,-7,-2,1};
        int ans = maxsubarr(nums);
        System.out.println("max sub arr is :- " + ans);
    }
}