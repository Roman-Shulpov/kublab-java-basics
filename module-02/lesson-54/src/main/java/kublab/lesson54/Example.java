package kublab.lesson54;

public class Example {
    public static void main(String[] args) {
        int[] first = {10, 20};
        int[] second = first;
        second[0] = 99;
        System.out.println(first[0]);
    }
}
