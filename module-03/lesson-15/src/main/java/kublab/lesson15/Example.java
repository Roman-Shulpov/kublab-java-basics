package kublab.lesson15;

public class Example {
    static void printVisit(String owner) {
        System.out.println("Вход: " + owner);
    }

    public static void main(String[] args) throws Exception {
        printVisit("Луна");
        printVisit("Мир");
    }
}
