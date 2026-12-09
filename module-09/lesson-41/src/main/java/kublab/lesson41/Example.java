package kublab.lesson41;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;

public class Example {
    public static void main(String[] args) throws Exception {
        int[] original = {4, 0, -1};
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) { output.writeObject(original); }
        try (ObjectInputStream input = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            if (input.readObject() instanceof int[] restored) {
                System.out.println(Arrays.toString(restored));
                System.out.println(Arrays.equals(original, restored));
            }
        }
    }
}
