package kublab.lesson57;

import java.util.Set;
import java.util.HashSet;

public class Example {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        tags.add("RPG");
        tags.add("KUB");
        System.out.println(tags.add("RPG"));
        System.out.println(tags.size());
    }
}
