package Day15;

import java.util.Arrays;

class DistributeCandies {
    public static int[] distributeCandies(int candies, int numPeople) {
        int[] res = new int[numPeople];
        int give = 1, i = 0;
        while (candies > 0) {
            res[i % numPeople] += Math.min(give, candies);
            candies -= give;
            give++;
            i++;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(distributeCandies(7, 4)));
        // Output: [1,2,3,1]
    }
}
