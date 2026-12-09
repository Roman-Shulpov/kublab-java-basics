package kublab.lesson19;

public class Example {
    static class Subscription {
        int visits;
        Subscription(int visits) { this.visits = visits; }
    }

    public static void main(String[] args) throws Exception {
        Subscription winter = new Subscription(5);
        System.out.println(winter.visits);
    }
}
