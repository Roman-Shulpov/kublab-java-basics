package kublab.lesson25;

import java.util.HashSet;

public class Example {
    static class Account {
        final int id;
        Account(int id) { this.id = id; }
        @Override public String toString() { return "Account #" + id; }
        @Override public boolean equals(Object other) { return other instanceof Account account && id == account.id; }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }

    public static void main(String[] args) throws Exception {
        HashSet<Account> accounts = new HashSet<>();
        accounts.add(new Account(17));
        accounts.add(new Account(17));
        System.out.println(accounts.iterator().next());
        System.out.println(accounts.size());
    }
}
