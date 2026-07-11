package Day15;
import java.util.HashMap;

class InterchangeableRectangles {
    public static long interchangeableRectangles(int[][] rectangles) {
        HashMap<Double, Long> map = new HashMap<>();
        long res = 0;
        for (int[] r : rectangles) {
            double ratio = (double) r[0] / r[1];
            long count = map.getOrDefault(ratio, 0L);
            res += count;
            map.put(ratio, count + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] rects = {{4,8},{3,6},{10,20},{15,30}};
        System.out.println(interchangeableRectangles(rects)); // Output: 6
    }
}
