package kublab.lesson44;

import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example {
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("readings", ".txt");
        try {
            Files.writeString(file, "17\n42\n");
            System.out.println(Files.readAllLines(file));
            try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                System.out.println(reader.readLine());
            }
        } finally { Files.deleteIfExists(file); }
    }
}
