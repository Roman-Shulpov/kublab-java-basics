package kublab.lesson36;

public class Example {
    public static void main(String[] args) throws Exception {
        for (String input : new String[] {"17", "нет"}) {
            try { System.out.println(Integer.parseInt(input)); }
            catch (NumberFormatException error) { System.out.println("Ошибка"); }
        }
    }
}
