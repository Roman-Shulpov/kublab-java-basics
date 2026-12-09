package kublab.lesson32;

public class Example {
    public static void main(String[] args) throws Exception {
        Integer optionalSeconds = null;
        int seconds = optionalSeconds == null ? 0 : optionalSeconds;
        System.out.println(seconds);
        System.out.println(Integer.parseInt("42"));
    }
}
