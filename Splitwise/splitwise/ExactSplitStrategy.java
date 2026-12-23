package splitwise;

import java.util.*;

public class ExactSplitStrategy implements SplitStrategy {

    @Override
    public List<Split> calculateSplits(double amount, List<User> users) {
        throw new UnsupportedOperationException(
            "Use the exact split method"
        );
    }

    public List<Split> calculateSplits(
        double amount,
        List<User> users,
        Map<User, Double> exactAmounts
    ) {
        List<Split> splits = new ArrayList<>();

        double total = 0;

        for (User user : users) {
            double share = exactAmounts.get(user);

            splits.add(new Split(user, share));
            total += share;
        }

        if (Math.abs(total - amount) > 0.001) {
            throw new IllegalArgumentException("Split amounts don't match expense");
        }

        return splits;
    }
}