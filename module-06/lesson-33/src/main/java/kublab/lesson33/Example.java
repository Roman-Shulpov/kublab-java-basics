package kublab.lesson33;

public class Example {
    static class Subscription {}
    static class VipSubscription extends Subscription { int bonus() { return 7; } }

    public static void main(String[] args) throws Exception {
        for (Subscription sub : new Subscription[]{new VipSubscription(), new Subscription()}) {
            if (sub instanceof VipSubscription vip) System.out.println(vip.bonus());
            else System.out.println(0);
        }
    }
}
