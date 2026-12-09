package kublab.lesson04;

public class Example {
    public static void main(String[] args) throws Exception {
        int remainingOrders = 2;
        while (remainingOrders > 0) {
            System.out.println("Выдаём: " + remainingOrders);
            remainingOrders--;
        }
        System.out.println("Готово");
    }
}
