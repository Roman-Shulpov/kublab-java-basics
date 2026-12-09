package kublab.lesson23;

public class Example {
    public static void main(String[] args) throws Exception {
        StringBuilder report = new StringBuilder();
        for (int visit : new int[] {1, 2, 3}) {
            if (!report.isEmpty()) report.append(", ");
            report.append(visit);
        }
        System.out.println(report.toString());
    }
}
