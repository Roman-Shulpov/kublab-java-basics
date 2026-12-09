package kublab.lesson28;

import java.time.LocalDate;

public class Example {
    public static void main(String[] args) throws Exception {
        LocalDate firstVisit = LocalDate.of(2026, 12, 7);
        System.out.println(firstVisit);
        System.out.println(firstVisit.getClass().getName());
    }
}
