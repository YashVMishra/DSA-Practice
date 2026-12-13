public class Best_Time_to_Buy_and_Sell_Stock {

    public static void main(String[] args) {
        int[] prices = new int[] { 7, 1, 5, 3, 6, 4 };
        System.out.println(maxProfit(prices));
    }

    // Intuition is simple, since we have to buy once and sell once
    // so while we iterate over the array keep always the minimum
    // price seen so far and with that minimum price check the profit
    // we can make with the current element
    // return the maximum profit we can make
    // Time complexity = O(n)
    // Space complexity = O(1)
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }

        return maxProfit;
    }
}