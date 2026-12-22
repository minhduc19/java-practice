package twointegersumii;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution solution = new Solution();

    // check(numbers, target, index1, index2) - indices start at 1, not 0
    private void check(int[] numbers, int target, int index1, int index2) {
        assertArrayEquals(new int[] {index1, index2}, solution.twoSum(numbers, target));
    }

    @Test
    void example() {
        check(new int[] {1, 2, 3, 4}, 3, 1, 2);
    }

    @Test
    void onlyTwoNumbers() {
        check(new int[] {5, 9}, 14, 1, 2);
    }

    @Test
    void firstAndLast() {
        check(new int[] {2, 3, 4}, 6, 1, 3);
    }

    @Test
    void lastTwo() {
        check(new int[] {1, 2, 3, 4}, 7, 3, 4);
    }

    @Test
    void pairInTheMiddle() {
        check(new int[] {1, 3, 4, 10}, 7, 2, 3);
    }

    @Test
    void sameValueTwice() {
        check(new int[] {1, 3, 3, 8}, 6, 2, 3);
    }

    @Test
    void doesNotUseSameElementTwice() {
        // 3 + 3 = 6, but there is only one 3
        check(new int[] {1, 3, 5}, 6, 1, 3);
    }

    @Test
    void negativeNumbers() {
        check(new int[] {-8, -5, -3, -1}, -8, 2, 3);
    }

    @Test
    void negativeAndPositive() {
        check(new int[] {-10, -2, 4, 7}, 5, 2, 4);
    }

    @Test
    void targetZero() {
        check(new int[] {-3, 0, 1, 3}, 0, 1, 4);
    }

    @Test
    void longestInput() {
        int[] numbers = new int[30_000];
        Arrays.fill(numbers, -1000);
        numbers[29_998] = 400;
        numbers[29_999] = 600;
        check(numbers, 1000, 29_999, 30_000);
    }
}
