package kublab.lesson64;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class Example {
    public static void main(String[] args) {
        List<Integer> prices = new ArrayList<>(List.of(40, 250, 100));
        prices.sort(Comparator.reverseOrder());
        System.out.println(prices);
    }
}
