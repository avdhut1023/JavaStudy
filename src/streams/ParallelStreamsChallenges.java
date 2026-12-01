package streams;

import java.util.List;
import java.util.Map;

import streams.StreamChallengeData.Employee;

import static streams.StreamChallengeData.EMPLOYEES;
import static streams.StreamChallengeData.NUMBERS;

public final class ParallelStreamsChallenges {
    private ParallelStreamsChallenges() {
    }

    public static List<String> parallelStreamSimple() {
        // Simple challenge
        // Map employee names to uppercase in parallel and retain encounter order.
        // Syntax: items.parallelStream()
        List<Employee> employees = EMPLOYEES;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> parallelStreamMedium() {
        // Medium challenge
        // Select active employees and return their names sorted alphabetically using a parallel
        // stream.
        // Syntax: items.parallelStream()
        List<Employee> employees = EMPLOYEES;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> parallelStreamAdvanced() {
        // Advanced challenge
        // Use a parallel stream to produce distinct department:skill pairs sorted alphabetically,
        // and compare the result with a sequential pipeline.
        // Syntax: items.parallelStream()
        List<Employee> employees = EMPLOYEES;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean parallelSimple() {
        // Simple challenge
        // Switch a stream to parallel and report its execution mode.
        // Syntax: stream.parallel(); stream.sequential(); stream.isParallel()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean parallelMedium() {
        // Medium challenge
        // Switch a parallel stream back to sequential and report its execution mode.
        // Syntax: stream.parallel(); stream.sequential(); stream.isParallel()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static boolean parallelAdvanced() {
        // Advanced challenge
        // Use fresh streams to check that the final mode switch determines execution mode in both
        // directions.
        // Syntax: stream.parallel(); stream.sequential(); stream.isParallel()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> unorderedSimple() {
        // Simple challenge
        // Return four elements from an unordered parallel stream in any order.
        // Syntax: stream.unordered()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> unorderedMedium() {
        // Medium challenge
        // Return up to three distinct even numbers in any order with a parallel stream.
        // Syntax: stream.unordered()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> unorderedAdvanced() {
        // Advanced challenge
        // Return up to three distinct even numbers from an unordered parallel stream, then sort only
        // the selected numbers for display.
        // Syntax: stream.unordered()
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long parallelReduceSimple() {
        // Simple challenge
        // Sum the numbers in parallel.
        // Syntax: stream.parallel().reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long parallelReduceMedium() {
        // Medium challenge
        // Compute the product of the numbers in parallel using the correct identity.
        // Syntax: stream.parallel().reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static long parallelReduceAdvanced() {
        // Advanced challenge
        // Compute a sum of cubes in parallel with a separate accumulator and associative combiner,
        // and check it against a sequential result.
        // Syntax: stream.parallel().reduce(identity, accumulator, combiner)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
