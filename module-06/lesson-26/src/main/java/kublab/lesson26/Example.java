package kublab.lesson26;

public class Example {
    static class Subscription {
        final String label;
        Subscription(String label) { this.label = label; }
        int priceCents() { return 120; }
    }
    static class VipSubscription extends Subscription {
        VipSubscription() { super("VIP"); }
        @Override int priceCents() { return 80; }
    }

    public static void main(String[] args) throws Exception {
        Subscription plan = new VipSubscription();
        System.out.println(plan.label + " " + plan.priceCents());
    }
}
