package kublab.lesson20;

public class Example {
    static class Account {
        final int balance;
        Account() { this(0); }
        Account(int initialBalance) {
            if (initialBalance < 0) throw new IllegalArgumentException("Баланс");
            this.balance = initialBalance;
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println(new Account().balance);
        System.out.println(new Account(25).balance);
    }
}
