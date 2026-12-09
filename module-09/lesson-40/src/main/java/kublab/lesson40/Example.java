package kublab.lesson40;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Example {
    record Reading(int value) implements Serializable {}

    public static void main(String[] args) throws Exception {
        Reading reading = new Reading(17);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) { output.writeObject(reading); }
        try (ObjectInputStream input = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            Reading restored = (Reading) input.readObject();
            System.out.println(restored.value());
        }
        System.out.println("sensor_id,value\n1," + reading.value());
    }
}
