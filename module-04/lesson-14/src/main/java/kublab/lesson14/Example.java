package kublab.lesson14;

public class Example {
    static class Subscription {
        int visits;
        Subscription(int visits) { this.visits = visits; }
        void use() { visits--; }
    }

    public static void main(String[] args) throws Exception {
        Subscription morning = new Subscription(3);
        Subscription evening = new Subscription(7);
        morning.use();
        System.out.println(morning.visits + " " + evening.visits);
    }
}
