package kublab.lesson55;

public class Example {
    record Product(String sku) {}
    public static void main(String[] args) {
        Product a = new Product("RPG");
        Product b = new Product("RPG");
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
    }
}
