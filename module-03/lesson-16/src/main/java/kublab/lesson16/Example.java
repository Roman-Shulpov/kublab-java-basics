package kublab.lesson16;

public class Example {
    static int remaining(int balance, int cost) { return balance - cost; }

    public static void main(String[] args) throws Exception {
        int left = remaining(12, 4);
        System.out.println(left);
        System.out.println(left >= 5);
    }
}
