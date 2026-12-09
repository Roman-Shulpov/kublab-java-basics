package kublab.lesson56;

import java.util.List;
import java.util.ArrayList;

public class Example {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("Меч");
        items.add("Щит");
        items.set(1, "Зелье");
        System.out.println(items.get(1));
        System.out.println(items.size());
    }
}
