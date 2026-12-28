package com.soares.exercism;

class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return new int[] { 0, 2, 5, 3, 7, 8, 4 };
    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1] += 1;
    }

    public boolean hasDayWithoutBirds() {
        for (int x : this.birdsPerDay) {
            if (x == 0) {
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        final int size = this.birdsPerDay.length;
        if (numberOfDays > size)
            numberOfDays = size;

        int cnt = 0;
        for (int i = 0; i < numberOfDays; i++) {
            cnt += this.birdsPerDay[i];
        }
        return cnt;
    }

    public int getBusyDays() {
        int busy = 0;
        for (int x : this.birdsPerDay) {
            if (x >= 5) {
                busy++;
            }
        }
        return busy;
    }
}
