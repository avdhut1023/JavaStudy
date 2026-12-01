package streams;

import java.util.List;

import streams.StreamChallengeData.Customer;
import streams.StreamChallengeData.Order;
import streams.StreamChallengeData.OrderStatus;

import static streams.StreamChallengeData.CUSTOMERS;
import static streams.StreamChallengeData.ORDERS;

public final class AntiJoinStreamsChallenges {
    private AntiJoinStreamsChallenges() {
    }

    public static List<String> antiJoinSimple() {
        // Simple challenge
        // Return customers with no order at all.
        // Syntax: left.stream().filter(item -> right.stream().noneMatch(predicate)); left.stream().filter(item -> !rightKeys.contains(key))
        List<Customer> customers = CUSTOMERS;
        List<Order> orders = ORDERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> antiJoinMedium() {
        // Medium challenge
        // Return customers with no PAID order even if they have a CANCELLED order.
        // Syntax: left.stream().filter(item -> right.stream().noneMatch(predicate)); left.stream().filter(item -> !rightKeys.contains(key))
        List<Customer> customers = CUSTOMERS;
        List<Order> orders = ORDERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> antiJoinAdvanced() {
        // Advanced challenge
        // Build a set of customer IDs with a PAID order of at least 500 and return customers absent
        // from it. Preserve customer encounter order.
        // Syntax: left.stream().filter(item -> right.stream().noneMatch(predicate)); left.stream().filter(item -> !rightKeys.contains(key))
        List<Customer> customers = CUSTOMERS;
        List<Order> orders = ORDERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
