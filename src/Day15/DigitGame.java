package Day15;

class DigitGame {
    public static boolean canWin(int[] nums) {
        int sum = 0;
        for (int n : nums) sum += n;
        return sum % 2 == 0;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        System.out.println(canWin(nums)); // Output: true
    }
}
