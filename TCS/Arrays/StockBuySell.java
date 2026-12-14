package TCS.Arrays;

import java.util.Scanner;

public class StockBuySell {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = s.nextInt();
        }

        int minbuy = Integer.MAX_VALUE;
        int maxprice = 0;
        for(int i=0;i<n;i++){
            minbuy = Math.min(minbuy,a[i]);
            maxprice = Math.max(maxprice , a[i]-minbuy);
        }
        System.out.println(maxprice);
    }
}
