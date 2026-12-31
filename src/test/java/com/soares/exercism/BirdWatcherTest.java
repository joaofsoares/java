package com.soares.exercism;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class BirdWatcherTest {

    private BirdWatcher birdWatcher;

    @Test
    void testLastWeek() {
        int[] currentWeek = { 0, 2, 5, 3, 7, 8, 4 };
        new BirdWatcher(currentWeek);
        int[] lastWeek = BirdWatcher.getLastWeek();
        assertArrayEquals(currentWeek, lastWeek);
    }

    @Test
    void testGetToday() {
        int[] currentWeek = { 1, 2, 3, 4 };
        birdWatcher = new BirdWatcher(currentWeek);
        int today = birdWatcher.getToday();
        assertEquals(4, today);
    }

    @Test
    void testIncrementToday() {
        int[] currentWeek = { 1, 2, 3, 4 };
        birdWatcher = new BirdWatcher(currentWeek);
        birdWatcher.incrementTodaysCount();
        int today = birdWatcher.getToday();
        assertEquals(5, today);
    }

    @Test
    void testHasDayWithoutBirds() {
        int[] currentWeek = { 2, 5, 0, 7, 4, 1 };
        birdWatcher = new BirdWatcher(currentWeek);
        boolean b = birdWatcher.hasDayWithoutBirds();
        assertTrue(b);
    }

    @Test
    void testCountDays() {
        int[] currentWeek = { 2, 5, 0, 7, 4, 1 };
        birdWatcher = new BirdWatcher(currentWeek);
        int count = birdWatcher.getCountForFirstDays(4);
        assertEquals(14, count);
    }

    @Test
    void testBusyDays() {
        int[] currentWeek = { 2, 5, 0, 7, 4, 1 };
        birdWatcher = new BirdWatcher(currentWeek);
        int busy = birdWatcher.getBusyDays();
        assertEquals(2, busy);
    }

}
