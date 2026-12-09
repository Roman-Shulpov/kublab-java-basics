package kublab.lesson39;

public class Example {
    static class SensorReader implements AutoCloseable {
        int read() { throw new IllegalStateException("Ошибка чтения"); }
        @Override public void close() { System.out.println("Закрыто"); }
    }

    public static void main(String[] args) throws Exception {
        try (SensorReader reader = new SensorReader()) { System.out.println(reader.read()); }
        catch (IllegalStateException error) { System.out.println(error.getMessage()); }
    }
}
