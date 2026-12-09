package kublab.lesson31;

public class Example {
    public static void main(String[] args) throws Exception {
        int seconds = 3_000_000;
        System.out.println((long) (seconds * 1000));
        System.out.println(seconds * 1000L);
        System.out.println((int) -2.9);
    }
}
