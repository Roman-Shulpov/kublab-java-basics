package kublab.lesson42;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example {
    static class Reading implements Serializable {
        private static final long serialVersionUID = 1L;
        int value = 17;
        transient String label = "свежий";
    }

    public static void main(String[] args) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) { output.writeObject(new Reading()); }
        try (ObjectInputStream input = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            Reading restored = (Reading) input.readObject();
            System.out.println(restored.value + " " + restored.label);
            Path csv = Files.createTempFile("reading", ".csv");
            try {
                Files.writeString(csv, "sensor_id,value\n1," + restored.value);
                System.out.println(Files.readString(csv));
            } finally { Files.deleteIfExists(csv); }
        }
    }
}
