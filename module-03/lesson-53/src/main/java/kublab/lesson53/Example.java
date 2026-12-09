package kublab.lesson53;

public class Example {
    static int cost(int p,int n){return p*n;}
    static int cost(int p,int n,int f){return cost(p,n)+f;}
    public static void main(String[] args) {
        System.out.println(cost(100, 3));
        System.out.println(cost(100, 3, 50));
    }
}
