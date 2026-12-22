package validpalindrome;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {
    private final Solution solution = new Solution();

    // Add your own cases here: 'input', expected
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            // LeetCode examples
            "'A man, a plan, a canal: Panama', true",
            "'race a car', false",
            "' ', true",
            // Simple words
            "'a', true",
            "'ab', false",
            "'abba', true",
            "'tacocat', true",
            "'tabacat', false",
            // Mixed case and punctuation
            "'Aa', true",
            "'.,', true",
            "'a.', true",
            "'ab_a', true",
            // Digits count as characters
            "'0P', false",
            "'1a2', false",
            "'12 21', true",
    })
    void checksPalindrome(String input, boolean expected) {
        assertEquals(expected, solution.isPalindrome(input));
    }

    @Test
    void handlesLongestInput() {
        assertTrue(solution.isPalindrome("a".repeat(200_000)));
    }
}
