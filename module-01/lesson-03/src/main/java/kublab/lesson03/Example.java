package kublab.lesson03;

public class Example {
    public static void main(String[] args) {
        String raw = "  KUB  ";
        String clean = raw.trim();
        System.out.println(clean);
        System.out.println(clean.length());
        System.out.println("Артикул: " + clean);
    }
}
