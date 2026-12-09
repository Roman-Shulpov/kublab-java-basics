package kublab.lesson24;

import java.util.Locale;

public class Example {
    public static void main(String[] args) throws Exception {
        System.out.printf("%-10s %5d%n", "Утро", 42);
        System.out.printf(Locale.ROOT, "%.2f%n", 2.5);
    }
}
