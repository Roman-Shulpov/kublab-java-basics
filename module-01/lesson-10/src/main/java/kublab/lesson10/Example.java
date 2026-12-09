package kublab.lesson10;

public class Example {
    public static void main(String[] args) throws Exception {
        int command = 2;
        String drink = switch (command) {
            case 1 -> "Чай";
            case 2 -> "Кофе";
            default -> "Неизвестно";
        };
        System.out.println(drink);
    }
}
