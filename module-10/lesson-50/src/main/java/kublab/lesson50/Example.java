package kublab.lesson50;

public class Example {
    static int sumDigits(long value) {
        if (value < 0) throw new IllegalArgumentException("Ожидается неотрицательное число");
        if (value == 0) return 0;
        return (int) (value % 10) + sumDigits(value / 10);
    }

    public static void main(String[] args) throws Exception {
        System.out.println(sumDigits(175));
        System.out.println(sumDigits(0));
        System.out.println(sumDigits(900000004));
    }
}
