package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static streams.StreamChallengeData.EXTRA_WORDS;
import static streams.StreamChallengeData.NUMBERS;
import static streams.StreamChallengeData.WORDS;

public final class StreamSourcesChallenges {
    private StreamSourcesChallenges() {
    }

    public static List<String> streamSimple() {
        // Simple challenge
        // Return the words in encounter order.
        // Syntax: items.stream()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> streamMedium() {
        // Medium challenge
        // Return the words longer than four letters.
        // Syntax: items.stream()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> streamAdvanced() {
        // Advanced challenge
        // Return the distinct words in alphabetical order.
        // Syntax: items.stream()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofSimple() {
        // Simple challenge
        // Create a stream of the first two words.
        // Syntax: Stream.of(values...)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofMedium() {
        // Medium challenge
        // Stream the first and last words in reverse position order.
        // Syntax: Stream.of(values...)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofAdvanced() {
        // Advanced challenge
        // Stream the first, middle and last words, then uppercase and deduplicate them.
        // Syntax: Stream.of(values...)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofNullableSimple() {
        // Simple challenge
        // Return a list containing the nullable alias if present.
        // Syntax: Stream.ofNullable(value)
        String alias = null; // Try again with a non-null alias.

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofNullableMedium() {
        // Medium challenge
        // Return the uppercase alias if present, using an empty string for a missing alias.
        // Syntax: Stream.ofNullable(value)
        String alias = null; // Try again with a non-null alias.

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> ofNullableAdvanced() {
        // Advanced challenge
        // Combine the primary name and nullable alias into a unique, encounter-ordered list,
        // omitting blanks.
        // Syntax: Stream.ofNullable(value)
        String primaryName = "Ada";
        String alias = null; // Try again with a non-null alias.

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> emptySimple() {
        // Simple challenge
        // Return an empty word list via a stream.
        // Syntax: Stream.empty()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> emptyMedium() {
        // Medium challenge
        // Use an empty stream when no word starts with the requested prefix.
        // Syntax: Stream.empty()
        List<String> words = WORDS;
        String prefix = "zz";

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> emptyAdvanced() {
        // Advanced challenge
        // Combine two optional word sources selected by the supplied flags, using empty streams for
        // disabled sources.
        // Syntax: Stream.empty()
        List<String> words = WORDS;
        boolean includeWords = true;
        boolean includeExtraWords = false;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> builderSimple() {
        // Simple challenge
        // Build a stream with the first word.
        // Syntax: Stream.<T>builder(); builder.add(value); builder.build()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> builderMedium() {
        // Medium challenge
        // Build a stream with the first three words in reverse order.
        // Syntax: Stream.<T>builder(); builder.add(value); builder.build()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> builderAdvanced() {
        // Advanced challenge
        // Build a stream with only words whose lengths are prime, preserving duplicates and order.
        // Syntax: Stream.<T>builder(); builder.add(value); builder.build()
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> generateSimple() {
        // Simple challenge
        // Generate three copies of the first word.
        // Syntax: Stream.generate(supplier).limit(n)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> generateMedium() {
        // Medium challenge
        // Generate a list with one uppercase copy of the first word for every input word.
        // Syntax: Stream.generate(supplier).limit(n)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> generateAdvanced() {
        // Advanced challenge
        // Generate eight alternating copies of the first two words using a sequential supplier with
        // local state.
        // Syntax: Stream.generate(supplier).limit(n)
        List<String> words = WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> iterateSimple() {
        // Simple challenge
        // Generate five integers starting at the first input number.
        // Syntax: Stream.iterate(seed, next); Stream.iterate(seed, hasNext, next)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> iterateMedium() {
        // Medium challenge
        // Generate powers of two beginning at the first input number and below the maximum plus one.
        // Syntax: Stream.iterate(seed, next); Stream.iterate(seed, hasNext, next)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> iterateAdvanced() {
        // Advanced challenge
        // Generate a Collatz sequence starting at the last input number and ending at its first 1,
        // inclusive.
        // Syntax: Stream.iterate(seed, next); Stream.iterate(seed, hasNext, next)
        List<Integer> numbers = NUMBERS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> concatSimple() {
        // Simple challenge
        // Append the extra words to the original words.
        // Syntax: Stream.concat(left, right)
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> concatMedium() {
        // Medium challenge
        // Join both lists and remove duplicates while preserving their first occurrence.
        // Syntax: Stream.concat(left, right)
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<String> concatAdvanced() {
        // Advanced challenge
        // Join two separately filtered sources, retaining long original words and short extra words,
        // then sort by length and alphabetical order.
        // Syntax: Stream.concat(left, right)
        List<String> words = WORDS;
        List<String> extraWords = EXTRA_WORDS;

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> arraysStreamSimple() {
        // Simple challenge
        // Return the array values as a list.
        // Syntax: Arrays.stream(array); Arrays.stream(array, fromInclusive, toExclusive)
        int[] values = {2, 4, 3, 6, 4, 7};

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> arraysStreamMedium() {
        // Medium challenge
        // Return values at indices 1 through 3 inclusive.
        // Syntax: Arrays.stream(array); Arrays.stream(array, fromInclusive, toExclusive)
        int[] values = {2, 4, 3, 6, 4, 7};

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }

    public static List<Integer> arraysStreamAdvanced() {
        // Advanced challenge
        // Combine the first two and last two values, preserving their order and eliminating
        // duplicates.
        // Syntax: Arrays.stream(array); Arrays.stream(array, fromInclusive, toExclusive)
        int[] values = {2, 4, 3, 6, 4, 7};

        // TODO: Implement the challenge.
        throw new UnsupportedOperationException("Exercise not implemented");
    }
}
