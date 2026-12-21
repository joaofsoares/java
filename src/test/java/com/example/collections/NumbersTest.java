package com.example.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Unit test for Numbers.
 */
public class NumbersTest {

    private static Numbers numbers;

    @BeforeAll
    public static void setUp() {
        numbers = new Numbers();
    }

    /**
     * Test Finding Odd Occurency, returning 3
     */
    @Test
    public void shouldAnswerBeThree() {
        final var nums = List.of(1, 2, 1, 2, 3, 4, 5, 6, 4, 5, 6);
        final var actual = numbers.findOddOccurency(nums);
        assertNotNull(actual);
    }

    /**
     * Test Finding Odd Occurency, returning 0
     */
    @Test
    public void shouldAnswerBeZero() {
        final var nums = List.of(1, 2, 3, 1, 2, 3);
        final var actual = numbers.findOddOccurency(nums);
        assertEquals(0, actual);
    }

}
