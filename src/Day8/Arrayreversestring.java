package Day8;

import java.util.Arrays;
public class Arrayreversestring {
    public static void main(String[] args){

        int[] nums = {1,2,3,4};
         int n = nums.length;


        int left= 0;
        int right = n-1;
        int temp;
        //swapping logic
        temp = nums[left];
        nums [left] = nums[right];
        nums[right] = temp;
        left++;
        right--;

        System.out.println(Arrays.toString(nums));
    }
}
