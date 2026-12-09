package kublab.lesson47;

public class Example {
    static class Event {
        final String name = "Демо";
        class Ticket { String label() { return Event.this.name + " · билет"; } }
        static class Row { int number() { return 17; } }
    }

    public static void main(String[] args) throws Exception {
        Event event = new Event();
        System.out.println(event.new Ticket().label());
        System.out.println(new Event.Row().number());
    }
}
