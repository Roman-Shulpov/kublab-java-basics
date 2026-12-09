package kublab.lesson08;

import java.util.Scanner;

public class Example {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner("1 0");
        int command;
        do {
            System.out.println("Меню");
            command = input.nextInt();
        } while (command != 0);
        System.out.println("Выход");
    }
}
