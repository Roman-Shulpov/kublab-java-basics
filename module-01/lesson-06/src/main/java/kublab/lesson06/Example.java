package kublab.lesson06;

public class Example {
    public static void main(String[] args) throws Exception {
        int total = 500;
        boolean coupon = true;
        if (total >= 500 && coupon) {
            total -= 50;
        }
        System.out.println(total);
    }
}
