package kublab.lesson29;

public class Example {
    static class Account {
        private final int balance;
        Account(int balance) { this.balance = balance; }
        public int balance() { return balance; }
    }

    public static void main(String[] args) throws Exception {
        Account account = new Account(42);
        System.out.println(account.balance());
    }
}
