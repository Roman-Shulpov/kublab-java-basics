package kublab.lesson18;

public class Example {
    static class Account {
        private int balance = 20;
        int balance() { return balance; }
        void setBalance(int nextBalance) {
            if (nextBalance < 0) throw new IllegalArgumentException("Отрицательный баланс");
            balance = nextBalance;
        }
    }

    public static void main(String[] args) throws Exception {
        Account account = new Account();
        try { account.setBalance(-3); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
        System.out.println(account.balance());
    }
}
