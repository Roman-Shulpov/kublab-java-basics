package kublab.lesson09;

public class Example {
    public static void main(String[] args) throws Exception {
        int totalCents = 0;
        for (int priceCents : new int[] {120, -1, 80, 0, 700}) {
            if (priceCents == 0) break;
            if (priceCents < 0) continue;
            totalCents += priceCents;
        }
        System.out.println(totalCents);
    }
}
