package kublab.lesson05;

public class Example {
    public static void main(String[] args) throws Exception {
        int total = 0;
        for (int position = 1; position <= 3; position++) {
            int priceCents = position * 100;
            total += priceCents;
        }
        System.out.println(total);
    }
}
