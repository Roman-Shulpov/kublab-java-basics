package kublab.lesson30;

public class Example {
    interface Plan { int priceCents(); }
    static class StandardPlan implements Plan { public int priceCents() { return 120; } }
    static class VipPlan implements Plan { public int priceCents() { return 80; } }

    public static void main(String[] args) throws Exception {
        for (Plan plan : new Plan[] {new StandardPlan(), new VipPlan()}) {
            System.out.println(plan.priceCents());
        }
    }
}
