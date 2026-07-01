import java.util.Arrays;

class Max {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 5, 4};

        int max = nums[0]; // initialize with first element

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Maximum value: " + max);
    }
}
