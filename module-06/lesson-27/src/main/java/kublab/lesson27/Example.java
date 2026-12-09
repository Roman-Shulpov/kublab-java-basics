package kublab.lesson27;

public class Example {
    interface ReceiptSink { void emit(String text); }
    static class ConsoleSink implements ReceiptSink {
        @Override public void emit(String text) { System.out.println(text); }
    }
    static void deliver(ReceiptSink sink) { sink.emit("Баланс обновлён"); }

    public static void main(String[] args) throws Exception {
        deliver(new ConsoleSink());
    }
}
