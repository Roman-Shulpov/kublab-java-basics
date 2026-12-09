package kublab.lesson34;

import java.util.ArrayList;
import java.util.List;

public class Example {
    static <T> T first(List<T> items) { return items.get(0); }

    public static void main(String[] args) throws Exception {
        List<String> names = new ArrayList<>();
        names.add("Луна");
        names.add("Мир");
        System.out.println(first(names));
        System.out.println(names.size());
    }
}
