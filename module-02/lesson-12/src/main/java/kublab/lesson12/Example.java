package kublab.lesson12;

public class Example {
    public static void main(String[] args) throws Exception {
        String[] drinks = {"Чай", "", "Какао"};
        for (String drink : drinks) {
            if (!drink.isBlank()) System.out.println(drink);
        }
    }
}
