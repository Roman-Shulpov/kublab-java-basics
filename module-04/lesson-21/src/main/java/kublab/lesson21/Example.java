package kublab.lesson21;

public class Example {
    static class Account {
        static int created;
        final int balance;
        Account(int balance) { this.balance = balance; created++; }
    }

    public static void main(String[] args) throws Exception {
        Account first = new Account(3);
        Account second = new Account(7);
        System.out.println(first.balance + " " + second.balance);
        System.out.println(Account.created);
    }
}
