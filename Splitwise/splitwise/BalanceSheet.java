package splitwise;

import java.util.*;

public class BalanceSheet {

    private Map<User, Double> balances = new HashMap<>();

    public void updateBalance(Expense expense) {

        User paidBy = expense.getPaidBy();
        double amount = expense.getAmount();

        balances.put(
            paidBy,
            balances.getOrDefault(paidBy, 0.0) + amount
        );

        for (Split split : expense.getSplits()) {

            User user = split.getUser();

            balances.put(
                user,
                balances.getOrDefault(user, 0.0) - split.getAmount()
            );
        }
    }

    public void showBalances() {

        for (Map.Entry<User, Double> entry : balances.entrySet()) {

            double balance = entry.getValue();

            if (Math.abs(balance) < 0.001) continue;

            String name = entry.getKey().getName();

            if (balance > 0) {
                System.out.println(name + " gets back: " + balance);
            } else {
                System.out.println(name + " owes: " + Math.abs(balance));
            }
        }
    }

    public void settleUp(User from, User to, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        double fromBalance = balances.getOrDefault(from, 0.0);
        double toBalance = balances.getOrDefault(to, 0.0);

        if (fromBalance >= 0 || toBalance <= 0 ||
            amount > Math.abs(fromBalance) || amount > toBalance) {
            throw new IllegalArgumentException("Invalid settlement");
        }

        balances.put(from, fromBalance + amount);
        balances.put(to, toBalance - amount);
    }
}
