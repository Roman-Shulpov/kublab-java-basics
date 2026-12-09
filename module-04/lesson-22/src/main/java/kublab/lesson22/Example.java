package kublab.lesson22;

import java.util.List;

public class Example {
    public static void main(String[] args) throws Exception {
        final int[] visits = {2};
        visits[0] = 3;
        System.out.println(visits[0]);
        List<Integer> snapshot = List.of(visits[0]);
        System.out.println(snapshot.size());
    }
}
