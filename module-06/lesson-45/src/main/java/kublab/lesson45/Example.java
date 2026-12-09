package kublab.lesson45;

public class Example {
    static abstract class Sensor {
        final String label;
        Sensor(String label) { this.label = label; }
        abstract int read();
        String report() { return label + ": " + read(); }
    }
    static class KitchenSensor extends Sensor {
        KitchenSensor() { super("Кухня"); }
        @Override int read() { return 17; }
    }

    public static void main(String[] args) throws Exception {
        Sensor sensor = new KitchenSensor();
        System.out.println(sensor.report());
    }
}
