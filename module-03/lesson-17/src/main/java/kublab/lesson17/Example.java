package kublab.lesson17;

public class Example {
    static int remaining(int available, int cost) { return available - cost; }

    public static void main(String[] args) throws Exception {
        int available = 20;
        System.out.println(remaining(available, 7));
        System.out.println(available);
    }
}
