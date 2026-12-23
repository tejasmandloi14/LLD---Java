package splitwise;

import java.util.List;

public class Expense {

    private User paidBy;
    private double amount;
    private List<Split> splits;

    public Expense(User paidBy, double amount, List<Split> splits) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.splits = splits;
    }

    public User getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public List<Split> getSplits() {
        return splits;
    }
}