// leetcode no 74
//  Search a 2D Matrix 

import java.util.*;
public class matrix {
    public static boolean search(int matrix [][],int target){
        int row = matrix.length;
        int colum = matrix[0].length;
        int lo =0, hi = row*colum-1;
        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            int r = mid/colum;
            int c = mid%colum;

            if(matrix[r][c] == target){
                return true;
            }
            else if ( matrix[r][c]<target){
                lo = mid +1;
            }
            else {
                hi = mid -1;
            }
        }
        return false;
    }
    public static void main(String args []){
        int mat [][] = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        int target = 3;
        boolean ans = search(mat, target);
        if (ans == true){
            System.out.println("element found");
        }
        else System.out.println("elment not found");
    }
}