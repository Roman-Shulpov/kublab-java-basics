package kublab.lesson35;

import java.util.ArrayList;
import java.util.List;

public class Example {
    static void copy(List<? extends Integer> source, List<? super Integer> target) {
        for (Integer value : source) target.add(value);
    }

    public static void main(String[] args) throws Exception {
        List<Number> readings = new ArrayList<>();
        copy(List.of(3, 7), readings);
        System.out.println(readings);
    }
}
