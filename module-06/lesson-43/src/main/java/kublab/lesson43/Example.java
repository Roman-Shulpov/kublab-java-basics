package kublab.lesson43;

import java.util.function.IntBinaryOperator;

public class Example {
    public static void main(String[] args) throws Exception {
        IntBinaryOperator anonymous = new IntBinaryOperator() {
            @Override public int applyAsInt(int left, int right) { return left + right; }
        };
        IntBinaryOperator concise = (left, right) -> left + right;
        System.out.println(anonymous.applyAsInt(5, 8));
        System.out.println(concise.applyAsInt(5, 8));
    }
}
