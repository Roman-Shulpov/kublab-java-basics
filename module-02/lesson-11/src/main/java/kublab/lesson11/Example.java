package kublab.lesson11;

import java.util.Arrays;

public class Example {
    public static void main(String[] args) throws Exception {
        int[] prices = {120, 80, 200};
        int[] sorted = Arrays.copyOf(prices, prices.length);
        Arrays.sort(sorted);
        System.out.println(Arrays.toString(prices));
        System.out.println(Arrays.toString(sorted));
    }
}
