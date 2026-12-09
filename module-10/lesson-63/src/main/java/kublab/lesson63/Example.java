package kublab.lesson63;

public class Example {
    static int fee(int total){return total>=500?0:100;}
    public static void main(String[] args) {
        System.out.println(fee(499));
        System.out.println(fee(500));
    }
}
