package kublab.lesson38;

import java.io.IOException;

public class Example {
    static String readReading(boolean available) throws IOException {
        if (!available) throw new IOException("Датчик недоступен");
        return "17";
    }

    public static void main(String[] args) throws Exception {
        try { System.out.println(readReading(false)); }
        catch (IOException error) { System.out.println(error.getMessage()); }
    }
}
