package kublab.lesson60;

import java.util.function.IntUnaryOperator;

public class Example {
    public static void main(String[] args) {
        IntUnaryOperator fee = price -> price + 50;
        System.out.println(fee.applyAsInt(200));
        System.out.println(fee.applyAsInt(0));
    }
}
