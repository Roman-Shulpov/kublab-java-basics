package kublab.lesson61;

import java.util.List;
import java.util.ArrayList;

public class Example {
    public static void main(String[] args) {
        List<Integer> prices = List.of(40, 100, 250);
        int total = prices.stream().filter(p -> p >= 100).mapToInt(p -> p).sum();
        System.out.println(total);
    }
}
