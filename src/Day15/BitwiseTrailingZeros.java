package Day15;

class BitwiseTrailingZeros {
    public static boolean hasTrailingZeros(int[] nums) {
        int evenCount = 0;
        for (int n : nums)
            if (n % 2 == 0) evenCount++;
        return evenCount >= 2;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        System.out.println(hasTrailingZeros(nums)); // Output: true
    }
}
