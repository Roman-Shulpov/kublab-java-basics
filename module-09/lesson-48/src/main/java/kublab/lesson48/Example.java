package kublab.lesson48;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Example {
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("report", ".txt");
        try {
            Files.writeString(file, "17\n");
            try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8, StandardOpenOption.APPEND)) {
                writer.write("42\n");
            }
            System.out.print(Files.readString(file));
        } finally { Files.deleteIfExists(file); }
    }
}
