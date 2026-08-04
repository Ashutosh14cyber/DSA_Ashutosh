package Array_medium;
/*🎯 Problem Statement
You are given an array where each element represents the price of a stock on a given day.
You can buy once and sell once.
Find the maximum profit you can achieve. If no profit is possible, return 0.

*
Step‑by‑Step Explanation
Keep track of the minimum price seen so far (minPrice).

At each day, calculate the profit if you sold today: arr[i] - minPrice.

Update maxProfit if this profit is greater than the current maxProfit.

Update minPrice if today’s price is lower than the previous minimum.

At the end, maxProfit is the answer.*/
public class StockBuySell {
    public static int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            // Step 1: update minPrice first
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            // Step 2: calculate profit
            int profit = prices[i] - minPrice;

            // Step 3: update maxProfit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum Profit = " + maxProfit(prices));
    
        // Output: 5 (Buy at 1, Sell at 6)
    }
}
/*
 * **************************************
 * Step‑by‑Step Dry Run (Detailed)
Array = [7, 1, 5, 3, 6, 4]

Day 1 (price = 7)

minPrice = 7

Profit = 7 - 7 = 0

maxProfit = 0

Day 2 (price = 1)

Update minPrice = 1 (since 1 < 7)

Profit = 1 - 1 = 0

maxProfit = 0

Day 3 (price = 5)

minPrice = 1 (unchanged)

Profit = 5 - 1 = 4

Update maxProfit = 4

Day 4 (price = 3)

minPrice = 1

Profit = 3 - 1 = 2

maxProfit stays 4

Day 5 (price = 6)

minPrice = 1

Profit = 6 - 1 = 5

Update maxProfit = 5

Day 6 (price = 4)

minPrice = 1

Profit = 4 - 1 = 3

maxProfit stays 5

Maximum Profit = 5

Buy at price 1 (Day 2), Sell at price 6 (Day 5).
 * */
