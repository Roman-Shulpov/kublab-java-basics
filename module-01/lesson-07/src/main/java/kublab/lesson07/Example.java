package kublab.lesson07;

import java.util.Scanner;

public class Example {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner("3\nЛуна Мир");
        int tableNumber = input.nextInt();
        input.nextLine();
        String guestName = input.nextLine();
        System.out.printf("Стол %d: %s%n", tableNumber, guestName);
    }
}
