package streams;

import java.util.List;
import java.util.Map;

public final class StreamChallengeData {
    private StreamChallengeData() {
    }

    public record Employee(String name, String department, int salary, boolean active, List<String> skills) {
    }

    public record Customer(int id, String name) {
    }

    public enum OrderStatus {
        PAID, CANCELLED
    }

    public record Order(int customerId, OrderStatus status, int amount) {
    }

    public record PayrollSummary(Map<String, Integer> totalsByDepartment, List<String> inactiveEmployeeNames) {
    }

    public static final List<String> WORDS = List.of(
            "pear", "plum", "apple", "pear", "fig", "banana", "peach", "plum");
    public static final List<String> EXTRA_WORDS = List.of("APPLE", "pear", "kiwi", "fig", "lime");
    public static final List<Integer> NUMBERS = List.of(2, 4, 4, 7, 3, 8, 6, 2, 10, 7);

    public static final List<Employee> EMPLOYEES = List.of(
            new Employee("Ada", "Engineering", 120_000, true, List.of("Java", "SQL")),
            new Employee("Ben", "Engineering", 105_000, true, List.of("Java", "Python")),
            new Employee("Chen", "Engineering", 105_000, false, List.of("Java", "Docker")),
            new Employee("Dia", "Sales", 86_000, true, List.of("CRM", "Excel")),
            new Employee("Eva", "Sales", 86_000, true, List.of("CRM", "SQL")),
            new Employee("Finn", "HR", 76_000, true, List.of()),
            new Employee("Gia", "Finance", 92_500, false, List.of("Excel")),
            new Employee("Hugo", "Operations", 80_000, false, List.of())
    );

    public static final Map<String, Integer> SALARY_THRESHOLDS = Map.of(
            "Engineering", 110_000, "Sales", 85_000, "HR", 78_000,
            "Finance", 95_000, "Operations", 80_000
    );

    public static final List<Customer> CUSTOMERS = List.of(
            new Customer(1, "Ada"), new Customer(2, "Ben"), new Customer(3, "Chen"),
            new Customer(4, "Dia"), new Customer(5, "Eva")
    );

    public static final List<Order> ORDERS = List.of(
            new Order(1, OrderStatus.PAID, 800),
            new Order(1, OrderStatus.PAID, 200),
            new Order(2, OrderStatus.CANCELLED, 900),
            new Order(3, OrderStatus.PAID, 300),
            new Order(5, OrderStatus.PAID, 500)
    );
}
