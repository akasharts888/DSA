package sliding_window;

public class Best_time_sell {
    static int maxProfit(int[] prices) {
        int best = 0;
        int l = 0;
        int r = 1;
        while (r < prices.length) {
            if (prices[l] < prices[r]) {
                int diff = prices[r] - prices[l];
                if (diff > best) {
                    best = diff;
                }
            } else {
                l = r;
            }
            r += 1;

        }
        return best;
    }

    public static void main(String args[]) {
        // int[] nums = { 10, 1, 5, 6, 7, 1 };

        int[] nums = { 5, 1, 5, 6, 7, 1, 10 };
        int result = maxProfit(nums);
        System.out.println(result);
    }
}
