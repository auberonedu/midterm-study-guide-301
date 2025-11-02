import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.*;
import org.junit.jupiter.api.Test;

public class PracticeTest {

    // TODO: Make more tests for maxDiff
    @Test
    void testMaxDiffPositiveAndNegative() {
        // Arrange
        int[] numbers = {8, -2, 9, -5};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        // Largest: 9, Smallest: -5, Difference: 9 - -5 = 14
        assertEquals(14, actual);
    }

    @Test
    void testMaxDiff_allNegative() {
        // Arrange
        int[] numbers = {-8, -2, -9, -5};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        // -2 - -9 = 7
        assertEquals(7, actual);
    }

    @Test
    void testMaxDiff_singleElement() {
        // Arrange
        int[] numbers = {-8};

        // Act
        int actual = Practice.maxDiff(numbers);

        // Assert
        assertEquals(0, actual);
    }
    

    // TODO: Make tests for each problem you solve
    @Test
    void testLongestWord_startsWithA() {
        List<String> words = new ArrayList<>();
        words.add("Al");
        words.add("JohnJohn123");
        words.add("Allen");
        words.add("aaaaaaaaaaaaaaaaaaaaaaaa");
        words.add("11111111111111111111111111111");

        String actual = Practice.longestWord(words, 'A');
        assertEquals("Allen", actual);
    }

    @Test
    void testLongestWord_startsWithNone() {
        List<String> words = new ArrayList<>();
        words.add("Al");
        words.add("JohnJohn123");
        words.add("Allen");
        words.add("aaaaaaaaaaaaaaaaaaaaaaaa");
        words.add("11111111111111111111111111111");

        String actual = Practice.longestWord(words, 'P');
        assertEquals(null, actual);
    }

    @Test
    void testCountWords() {
        Set<String> words = new HashSet<>();
        words.add("Al");
        words.add("JohnJohn123");
        words.add("Allen");
        words.add("aaaaaaaaaaaaaaaaaaaaaaaa");
        words.add("11111111111111111111111111111");

        int actual = Practice.countWords(1, 15, words);
        assertEquals(3, actual);
    }

    @Test
    void testCountWords_emptySet() {
        Set<String> words = new HashSet<>();

        int actual = Practice.countWords(1, 15, words);
        assertEquals(0, actual);
    }

    @Test
    void testCountWords_noneApply() {
        Set<String> words = new HashSet<>();
        words.add("Al");
        words.add("JohnJohn123");
        words.add("Allen");
        int actual = Practice.countWords(15, 20, words);
        assertEquals(0, actual);
    }
    
    @Test
    void testDifferenceOddEven_mixed() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, 4);
        numbers.put(2, 2);
        numbers.put(3, 1);
        numbers.put(4, 5);

        // even count : 2 odd count : 2  2 - 2 = 0
        int actual = Practice.differenceOddEven(numbers);
        assertEquals(0, actual);
    }

    @Test
    void testDifferenceOddEven_allEven() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, 4);
        numbers.put(2, 2);
        numbers.put(3, 8);
        numbers.put(4, 10);

        // odd(0) - even(4) = -4
        int actual = Practice.differenceOddEven(numbers);
        assertEquals(-4, actual);
    }

    @Test
    void testDifferenceOddEven_allOdd() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, 3);
        numbers.put(2, 1);
        numbers.put(3, 9);
        numbers.put(4, 11);

        // odd(4) - even(0) = 4
        int actual = Practice.differenceOddEven(numbers);
        assertEquals(4, actual);
    }

    @Test
    void testSecondLargest() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, null);
        numbers.put(2, null);
        numbers.put(3, null);
        numbers.put(4, null);

        int actual = Practice.secondLargest(numbers);
        assertEquals(3, actual);
    }

    @Test
    void testSecondLargest_twoEntries() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, null);
        numbers.put(2, null);

        int actual = Practice.secondLargest(numbers);
        assertEquals(1, actual);
    }

    @Test
    void testSecondLargest_singleEntry() {
        Map<Integer, Integer> numbers = new HashMap<>();
        numbers.put(1, null);

        assertThrows(NullPointerException.class, () -> {
            Practice.secondLargest(numbers);
        });
    }
}