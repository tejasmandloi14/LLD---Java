package splitwise;

import java.util.*;

public class ExpenseManager {

    private List<Expense> expenses = new ArrayList<>();
    private BalanceSheet balanceSheet = new BalanceSheet();

    public void addExpense(
        User paidBy,
        double amount,
        List<User> users,
        SplitStrategy strategy
    ) {

        List<Split> splits = strategy.calculateSplits(amount, users);

        Expense expense = new Expense(paidBy, amount, splits);

        expenses.add(expense);

        balanceSheet.updateBalance(expense);
    }

    public void showBalances() {
        balanceSheet.showBalances();
    }

    public void settleUp(User from, User to, double amount) {
        balanceSheet.settleUp(from, to, amount);
    }
}