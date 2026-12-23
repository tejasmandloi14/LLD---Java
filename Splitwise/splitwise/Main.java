package splitwise;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        User u1 = new User("1", "A");
        User u2 = new User("2", "B");
        User u3 = new User("3", "C");

        Group group = new Group("G1", "Friends");

        group.addMember(u1);
        group.addMember(u2);
        group.addMember(u3);

        ExpenseManager manager = new ExpenseManager();

        // A pays 900, split equally
        manager.addExpense(
            u1,
            900,
            group.getMembers(),
            new EqualSplitStrategy()
        );
        

        System.out.println("---- Initial Balances ----");
        manager.showBalances();

        // B settles 300
        // (For this simple net-balance model, B's net balance is settled.)
        System.out.println("\n---- After Settlement ----");
        manager.settleUp(u2, u1, 300);
        manager.showBalances();
        // We'll expose settleUp through ExpenseManager next.
    }
}