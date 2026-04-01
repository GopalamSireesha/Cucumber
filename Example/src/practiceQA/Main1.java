package practiceQA;

import java.util.Scanner;

public class Main1 {

    /**
     * Returns an array: {maxProfit, buyDayIndex, sellDayIndex}
     * - buyDayIndex and sellDayIndex are 0-based indices of the input array.
     */
    public int[] stocks(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        int minDay = 0;
        int buyDay = 0;
        int sellDay = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minDay = i;
            } else if ((prices[i] - minPrice) > maxProfit) {
                maxProfit = prices[i] - minPrice;
                buyDay = minDay;
                sellDay = i;
            }
        }

        return new int[] { maxProfit, buyDay, sellDay };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of days");
        int n = sc.nextInt();
        if (n <= 1) {
            System.out.println("No of days must be 2 or more days");
            sc.close();
            return;
        }

        System.out.println("Enter the stocks");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Main1 s = new Main1();
        int[] k = s.stocks(arr);

        // Print indices as 0-based (as per your original code)
        System.out.println("Max Profit " + k[0] + " buy day " + k[1] + " Sell day " + k[2]);

        // If you want 1-based day numbers instead, use this line:
        // System.out.println("Max Profit " + k[0] + " buy day " + (k[1] + 1) + " Sell day " + (k[2] + 1));

        sc.close();
    }
}