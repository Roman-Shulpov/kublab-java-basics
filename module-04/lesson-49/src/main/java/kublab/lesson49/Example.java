package kublab.lesson49;

public class Example {
    enum Status {
        NEW("new", "Новая"), RUNNING("running", "Идёт"), DONE("done", "Готово");
        private final String code;
        private final String label;
        Status(String code, String label) { this.code = code; this.label = label; }
        String code() { return code; }
        String label() { return label; }
    }

    public static void main(String[] args) throws Exception {
        Status status = Status.DONE;
        System.out.println(status.code());
        System.out.println(status.label());
    }
}
