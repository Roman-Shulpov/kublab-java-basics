package kublab.lesson46;

public class Example {
    public static void main(String[] args) throws Exception {
        String literal = "готово";
        String copy = new String("готово");
        System.out.println(literal == copy);
        System.out.println(literal.equals(copy));
        System.out.println(literal == copy.intern());
        System.out.println("FB".hashCode() == "Ea".hashCode());
    }
}
