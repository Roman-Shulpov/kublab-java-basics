package kublab.lesson37;

public class Example {
    static class InvalidSensorDataException extends Exception {
        InvalidSensorDataException(String message) { super(message); }
    }
    static int validate(int reading) throws InvalidSensorDataException {
        if (reading < 0) throw new InvalidSensorDataException("Недопустимо: " + reading);
        return reading;
    }

    public static void main(String[] args) throws Exception {
        try { System.out.println(validate(-3)); }
        catch (InvalidSensorDataException error) { System.out.println(error.getMessage()); }
    }
}
