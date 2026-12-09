package kublab.lesson59;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class Example {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(List.of(5, 0, 8));
        Iterator<Integer> it = values.iterator();
        while (it.hasNext()) {
            if (it.next() <= 0) it.remove();
        }
        System.out.println(values);
    }
}
