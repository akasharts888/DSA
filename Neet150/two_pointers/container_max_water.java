package two_pointers;

public class container_max_water {
    static int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int best = 0;

        while (l < r) {
            int width = r - l;
            int area = width * Math.min(heights[l], heights[r]);
            if (area > best) {
                best = area;
            }

            if (heights[l] < heights[r]) {
                l += 1;
            } else {
                r -= 1;
            }

        }
        return best;
    }

    public static void main(String args[]) {
        int[] nums = { 1, 7, 2, 5, 4, 7, 3, 6 };

        // int[] nums = { 1, 2, 3, 4 };
        int result = maxArea(nums);
        System.out.println(result);
    }
}
