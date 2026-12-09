package kublab.lesson58;

import java.util.Map;
import java.util.HashMap;

public class Example {
    public static void main(String[] args) {
        Map<String,Integer> stock = new HashMap<>();
        stock.put("RPG", 3);
        stock.put("RPG", stock.getOrDefault("RPG", 0) + 2);
        System.out.println(stock.get("RPG"));
        System.out.println(stock.getOrDefault("KUB", 0));
    }
}
