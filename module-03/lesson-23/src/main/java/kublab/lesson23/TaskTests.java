package kublab.lesson23;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class TaskTests {
    private static final boolean COLOR = System.getenv("NO_COLOR") == null;
    private static void say(String message, String color) {
        System.out.println(COLOR ? "\033[" + color + "m" + message + "\033[0m" : message);
    }
    public static void main(String[] args) {
        say("KubLab | Java | Задание 23", "1;36");
        System.out.println("────────────────────────────────────────");
        say("01  Локальная проверка", "1;36");
        try {
            Path source = locate();
            if (source == null) throw new IllegalStateException("Не найден Main.java. Открой корень учебного проекта.");
            say("[1/2] Открытый тест", "36");
            check("Луна 7", "Луна,Луна,Луна,Луна,Луна,Луна,Луна");
            say("  OK · Тест пройден", "32");
            say("[2/2] Открытый тест", "36");
            check("Юг 0", "");
            say("  OK · Тест пройден", "32");
            System.out.println("────────────────────────────────────────");
            say("02  Серверная проверка", "1;36");
            say("Открытые тесты пройдены.", "32");
            System.out.println("Дождись окончания проверки. Код появится автоматически.");
            var request = HttpRequest.newBuilder(URI.create("https://kubteam.ru/KubLab/api/java/check/23"))
                .timeout(Duration.ofSeconds(90)).header("Content-Type", "text/plain; charset=UTF-8")
                .POST(HttpRequest.BodyPublishers.ofFile(source)).build();
            var response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8)).build()
                .send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            String code = response.body().strip();
            if (response.statusCode() != 200 || !code.matches("[A-F0-9]{4}(-[A-F0-9]{4}){2}")) {
                say("Зачёт пока не получен. " + code.substring(0, Math.min(1200, code.length())), "33");
                System.exit(1);
            }
            say("03  Результат · 100%", "1;32");
            System.out.println("────────────────────────────────────────");
            say("КОД ЗАЧЁТА: " + code, "1;32");
            System.out.println("────────────────────────────────────────");
            System.out.println("Вставь код в поле зачёта этого урока.");
        } catch (AssertionError | Exception error) {
            say("Проверка не пройдена: " + error.getMessage(), "31");
            System.exit(1);
        }
    }
    private static Path locate() {
        Path dir = Path.of("").toAbsolutePath();
        for (; dir != null; dir = dir.getParent()) {
            Path leaf = dir.resolve("src/main/java/kublab/lesson23/Main.java");
            if (Files.isRegularFile(leaf)) return leaf;
            Path root = dir.resolve("module-03/lesson-23/src/main/java/kublab/lesson23/Main.java");
            if (Files.isRegularFile(root)) return root;
        }
        return null;
    }
    private static void check(String input, String expected) throws Exception {
        Path temp = Files.createTempDirectory("kublab-");
        Process program = null;
        try {
            String sep = System.getProperty("path.separator");
            String[] entries = System.getProperty("java.class.path").split(java.util.regex.Pattern.quote(sep));
            String cp = String.join(sep, java.util.Arrays.stream(entries).map(p -> Path.of(p).toAbsolutePath().toString()).toList());
            Path in = temp.resolve("stdin.txt"), out = temp.resolve("stdout.txt"), err = temp.resolve("stderr.txt");
            Files.writeString(in, input + "\n", StandardCharsets.UTF_8);
            String binary = Path.of(System.getProperty("java.home"), "bin", "java").toString();
            program = new ProcessBuilder(binary, "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8",
                "-cp", cp, Main.class.getName()).directory(temp.toFile()).redirectInput(in.toFile())
                .redirectOutput(out.toFile()).redirectError(err.toFile()).start();
            if (!program.waitFor(5, TimeUnit.SECONDS)) {
                program.destroyForcibly(); program.waitFor();
                throw new AssertionError("Программа не завершилась за 5 секунд.");
            }
            String actual = Files.readString(out, StandardCharsets.UTF_8).replace("\r\n", "\n").strip();
            if (program.exitValue() != 0) throw new AssertionError(Files.readString(err, StandardCharsets.UTF_8));
            if (!actual.equals(expected.strip())) throw new AssertionError("Ввод: " + input + "\nОжидалось: " + expected + "\nПолучено: " + actual);
        } finally {
            if (program != null && program.isAlive()) program.destroyForcibly();
            try (var paths = Files.walk(temp)) {
                for (Path path : paths.sorted(java.util.Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
            }
        }
    }
}
