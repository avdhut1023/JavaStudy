package streams;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import streams.StreamChallengeData.Employee;

import static streams.StreamChallengeData.EMPLOYEES;
import static streams.StreamChallengeData.EXTRA_WORDS;
import static streams.StreamChallengeData.NUMBERS;
import static streams.StreamChallengeData.WORDS;

public final class TerminalStreamsChallenges {
    private TerminalStreamsChallenges() {
    }

   public static void main(String[] args) {
        System.out.println(new TerminalStreamsChallenges().toListSimple());

    }
    public static List<String> toListSimple() {
        // Simple challenge
        // Return the employee names in encounter order.
        // Syntax: stream.toList()
        List<Employee> employees = EMPLOYEES;
        //employees.stream().map(Employee::name).toList();
        return employees.stream().map(emp-> emp.name()).collect(Collectors.toList());
        // TODO: Implement the challenge.
      //  //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> toListMedium() {
        // Medium challenge
        // Return the active employee names in alphabetical order.
        // Syntax: stream.toList()

        List<Employee> employees = EMPLOYEES;
           return employees.stream().map(Employee::name).sorted().collect(Collectors.toList());
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> toListAdvanced() {
        // Advanced challenge
        // Return one uppercased name per active employee with at least two skills and confirm the
        // returned list rejects mutation.
        // Syntax: stream.toList()
        List<Employee> employees = EMPLOYEES;
        return employees.stream().filter(emp->emp.skills().size()>2).map(Employee::name).map(String::toUpperCase).toList();

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String[] toArraySimple() {
        // Simple challenge
        // Return employee names in a String array.
        // Syntax: stream.toArray(); stream.toArray(String[]::new)
        List<Employee> employees = EMPLOYEES;
            return employees.stream().map(Employee::name).toArray(String[]::new);
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String[] toArrayMedium() {
        // Medium challenge
        // Return distinct skills in a sorted String array.
        // Syntax: stream.toArray(); stream.toArray(String[]::new)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().flatMap(emp->emp.skills().stream()).toArray(String[]::new);
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static String[] toArrayAdvanced() {
        // Advanced challenge
        // Return names of the three highest-paid employees, breaking ties alphabetically, in a
        // String array.
        // Syntax: stream.toArray(); stream.toArray(String[]::new)

        List<Employee> employees = EMPLOYEES;
            return employees.stream().sorted(Comparator.comparing(Employee::salary)).toArray(String[]::new);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachSimple() {
        // Simple challenge
        // Print every word with a sequential stream.
        // Syntax: stream.forEach(action)
        List<String> words = WORDS;
        words.stream().forEach(word-> System.out.println(word));
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachMedium() {
        // Medium challenge
        // Print words longer than four letters in uppercase.
        // Syntax: stream.forEach(action)
        List<String> words = WORDS;
         words.stream().map(word-> word.length()>4?word.toUpperCase(): word).forEach(System.out::println);
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachAdvanced() {
        // Advanced challenge
        // Print each unique word with its length using a parallel stream and allow any output order.
        // Syntax: stream.forEach(action)
        List<String> words = WORDS;
        words.parallelStream().distinct().forEach(word-> System.out.println(word));
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachOrderedSimple() {
        // Simple challenge
        // Print the words in encounter order.
        // Syntax: stream.forEachOrdered(action)
        List<String> words = WORDS;
        words.stream().forEachOrdered(System.out::println);
        // TODO: Implement the challenge.
        ////throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachOrderedMedium() {
        // Medium challenge
        // Print distinct words in encounter order using a parallel stream.
        // Syntax: stream.forEachOrdered(action)
        List<String> words = WORDS;
        words.stream().distinct().forEachOrdered(System.out::println);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static void forEachOrderedAdvanced() {
        // Advanced challenge
        // Print sorted distinct words from the combined sources in numbered lines using a parallel
        // stream and ordered terminal traversal.
        // Syntax: stream.forEachOrdered(action)
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

        AtomicInteger line = new AtomicInteger(1);

        Stream.concat(words.stream(), extraWords.stream())
                .parallel()
                .distinct()
                .sorted()
                .forEachOrdered(word -> System.out.println(line.getAndIncrement() + ". " + word));
        
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long countSimple() {
        // Simple challenge
        // Count employees.
        // Syntax: stream.count()
        List<Employee> employees = EMPLOYEES;
        return employees.stream().count();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long countMedium() {
        // Medium challenge
        // Count active employees in Engineering.
        // Syntax: stream.count()
        List<Employee> employees = EMPLOYEES;
       return employees.stream().filter(emp-> emp.department().equalsIgnoreCase("engineering")).count();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long countAdvanced() {
        // Advanced challenge
        // Count distinct departments represented by employees with at least two skills.
        // Syntax: stream.count()
        List<Employee> employees = EMPLOYEES;
            return employees.stream()
                .filter(emp -> emp.skills().size() >= 2)
                .map(Employee::department)
                .distinct()
                .count();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> minSimple() {
        // Simple challenge
        // Find the employee with minimum salary.
        // Syntax: stream.min(comparator)
        List<Employee> employees = EMPLOYEES;
              return employees.stream().min(Comparator.comparing(Employee::salary));
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> minMedium() {
        // Medium challenge
        // Find the lowest-paid active employee, breaking ties alphabetically.
        // Syntax: stream.min(comparator)
        List<Employee> employees = EMPLOYEES;
        return  employees.stream().filter(emp->  emp.active()).min(Comparator.comparing(Employee::salary));
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> minAdvanced() {
        // Advanced challenge
        // Among active employees with at least two skills, select the one with the fewest skills,
        // then lowest salary, then alphabetically first name.
        // Syntax: stream.min(comparator)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().filter(emp-> emp.skills().size() <= 1).min(Comparator.comparing(Employee::salary));
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> maxSimple() {
        // Simple challenge
        // Find the employee with maximum salary.
        // Syntax: stream.max(comparator)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().max(Comparator.comparing(Employee::salary));
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> maxMedium() {
        // Medium challenge
        // Find the highest-paid employee in Sales.
        // Syntax: stream.max(comparator)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().filter(emp-> emp.department().equalsIgnoreCase("sales")).min(Comparator.comparing(Employee::salary));
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<Employee> maxAdvanced() {
        // Advanced challenge
        // Find the active employee with the most skills, then highest salary, then alphabetically
        // first name.
        // Syntax: stream.max(comparator)
        List<Employee> employees = EMPLOYEES;
        Optional<Employee> topActiveEmployee = employees.stream()
                .filter(Employee::active) // or Employee::active if Employee is a record
                .max(Comparator
                        .comparingInt((Employee e) -> e.skills().size()) // 1. Most skills wins (larger int > smaller int)
                        .thenComparingInt(Employee::salary)           // 2. Highest salary wins (use comparing(Employee::getSalary) if BigDecimal)
                        .thenComparing(Employee::name, Comparator.reverseOrder()) // 3. Alphabetically first wins ("Alice" > "Bob")
                );
        return  topActiveEmployee;
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findFirstSimple() {
        // Simple challenge
        // Find the first word.
        // Syntax: stream.findFirst()
        List<String> words = WORDS;
            return words.stream().findFirst();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findFirstMedium() {
        // Medium challenge
        // Find the first word longer than four letters.
        // Syntax: stream.findFirst()
        List<String> words = WORDS;
        return words.stream().filter(word-> word.length()>4).findFirst();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findFirstAdvanced() {
        // Advanced challenge
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

// 1. Pre-build a lowercase lookup Set for O(1) case-insensitive checks across threads
        Set<String> extraLower = extraWords.stream()
                .filter(Objects::nonNull)
                .map(w -> w.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());

// 2. Parallel stream over original words preserving List encounter order
        Optional<String> firstAbsentWord = words.parallelStream()
                .filter(Objects::nonNull)
                .filter(word -> !extraLower.contains(word.toLowerCase(Locale.ROOT)))
                .findFirst(); // Preserves original casing & encounter order of `words`
        return firstAbsentWord;

        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findAnySimple() {
        // Simple challenge
        // Find any word.
        // Syntax: stream.findAny()
        List<String> words = WORDS;
            return words.stream().findAny();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findAnyMedium() {
        // Medium challenge
        // Find any word starting with the requested prefix using a parallel stream.
        // Syntax: stream.findAny()
        List<String> words = WORDS;
        String prefix = "pe";
        return words.stream().filter(word -> word.startsWith(prefix)).findAny();
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static Optional<String> findAnyAdvanced() {
        // Advanced challenge
        // Find any word in both sources ignoring case using a parallel stream, or return an empty
        // Optional if there is no overlap.
        // Syntax: stream.findAny()
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

        Set<String> extraLower = extraWords.stream()
                .filter(Objects::nonNull)
                .map(w -> w.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());

// 2. Parallel stream over original words preserving List encounter order
        Optional<String> firstAbsentWord = words.parallelStream()
                .filter(Objects::nonNull)
                .filter(word -> extraLower.contains(word.toLowerCase(Locale.ROOT)))
                .findAny(); // Preserves original casing & encounter order of `words`
        return firstAbsentWord;
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean anyMatchSimple() {
        // Simple challenge
        // Check whether any employee is inactive.
        // Syntax: stream.anyMatch(predicate)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().anyMatch(emp-> !emp.active());
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean anyMatchMedium() {
        // Medium challenge
        // Check whether an active employee earns at least 100000.
        // Syntax: stream.anyMatch(predicate)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().anyMatch(emp-> emp.active() && emp.salary()>100000);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean anyMatchAdvanced() {
        // Advanced challenge
        // Check whether any department has both an active and an inactive employee.
        // Syntax: stream.anyMatch(predicate)
        List<Employee> employees = EMPLOYEES;



        boolean hasMixedStatusDept = employees.stream()
                .filter(e -> e != null && e.department() != null) // or e.department() if Employee is a record
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.mapping(Employee::active, Collectors.toSet())
                ))
                .values()
                .stream()
                .anyMatch(statuses -> statuses.size() == 2); // Set<Boolean> has size 2 iff it holds BOTH true and false
            return  hasMixedStatusDept;
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean allMatchSimple() {
        // Simple challenge
        // Check whether all employees have positive salaries.
        // Syntax: stream.allMatch(predicate)
        List<Employee> employees = EMPLOYEES;
        return employees.stream().allMatch(emp-> emp.salary()>=0);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean allMatchMedium() {
        // Medium challenge
        // Check whether all active employees have at least one skill.
        // Syntax: stream.allMatch(predicate)
        List<Employee> employees = EMPLOYEES;
            return employees.stream().filter(Employee::active).allMatch(emp-> emp.skills().size()>0);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean allMatchAdvanced() {
        // Advanced challenge
        // Check whether every department with at least two employees has an active employee with
        // Java as a skill.
        // Syntax: stream.allMatch(predicate)
        List<Employee> employees = EMPLOYEES;
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::department))
                .values()
                .stream()
                .filter(deptEmployees -> deptEmployees.size() >= 2)
                .allMatch(deptEmployees -> deptEmployees.stream()
                        .anyMatch(emp -> emp.active() && emp.skills().contains("Java"))
                );
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean noneMatchSimple() {
        // Simple challenge
        // Check whether no employee has a negative salary.
        // Syntax: stream.noneMatch(predicate)
        List<Employee> employees = EMPLOYEES;
            return employees.stream().noneMatch(emp-> emp.salary()>=0);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean noneMatchMedium() {
        // Medium challenge
        // Check whether no inactive employee earns at least 100000.
        // Syntax: stream.noneMatch(predicate)
        List<Employee> employees = EMPLOYEES;
            return employees.stream().noneMatch(emp-> !emp.active() && emp.salary()>100000);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean noneMatchAdvanced() {
        // Advanced challenge
        // Check that no two different employees in the same department share both a salary and a
        // skill.
        // Syntax: stream.noneMatch(predicate)
        List<Employee> employees = EMPLOYEES;


        record DeptSalarySkill(String department, double salary, String skill) {}
// Change `double salary` to `int` or `BigDecimal` to match Employee::salary return type

        boolean noCollision = employees.stream()
                .distinct() // Ensures "two DIFFERENT employees" if the input list can repeat the same Employee
                .flatMap(emp -> emp.skills().stream()
                        .distinct() // Prevents one employee with duplicate skills (e.g. ["Java", "Java"]) from colliding with themselves
                        .map(skill -> new DeptSalarySkill(emp.department(), emp.salary(), skill))
                )
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values()
                .stream()
                .noneMatch(count -> count > 1);
        return noCollision;
            // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int reduceSimple() {
        // Simple challenge
        // Sum the numbers using an identity value.
        // Syntax: stream.reduce(operator); stream.reduce(identity, operator); stream.reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;
            return numbers.stream().reduce(0, Integer::sum);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int reduceMedium() {
        // Medium challenge
        // Find the product of the distinct even numbers using the overload without an identity and
        // return 1 for empty input.
        // Syntax: stream.reduce(operator); stream.reduce(identity, operator); stream.reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;
        return numbers.stream()
                .distinct()
                .filter(num -> num % 2 == 0)
                .reduce((a, b) -> a * b)
                .orElse(1);
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static int reduceAdvanced() {
        // Advanced challenge
        // Reduce a parallel stream to the sum of squares using the three-argument overload and a
        // compatible combiner.
        // Syntax: stream.reduce(operator); stream.reduce(identity, operator); stream.reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;
        return numbers.parallelStream()
                .reduce(
                        0,
                        (subtotal, num) -> subtotal + num * num,
                        Integer::sum
                );
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> collectSimple() {
        // Simple challenge
        // Collect the words into a mutable ArrayList.
        // Syntax: stream.collect(collector); stream.collect(supplier, accumulator, combiner)
        List<String> words = WORDS;
         return words.stream().collect(Collectors.toList());
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> collectMedium() {
        // Medium challenge
        // Collect distinct words in alphabetical order into a mutable list.
        // Syntax: stream.collect(collector); stream.collect(supplier, accumulator, combiner)
        List<String> words = WORDS;
        return words.stream().sorted().collect(Collectors.toList());
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> collectAdvanced() {
        // Advanced challenge
        // Use the three-argument overload with a parallel stream to collect uppercase words in
        // encounter order.
        // Syntax: stream.collect(collector); stream.collect(supplier, accumulator, combiner)
        List<String> words = WORDS;
            return words.parallelStream().map(String::toUpperCase).collect(Collectors.toList());
        // TODO: Implement the challenge.
        //throw new UnsupportedOperationException("Exercise not implemented");
    }
}
