package com.soares.exercism;

public class CarsAssemble {

	public double productionRatePerHour(int speed) {
		var success = 1.0;

		if (speed > 4 && speed < 9) {
			success = 0.9;
		} else if (speed == 9) {
			success = 0.8;
		} else if (speed == 10) {
			success = 0.77;
		}

		return speed * 221 * success;
	}

	public int workingItemsPerMinute(int speed) {
		final var hour = productionRatePerHour(speed);
		return (int) (hour / 60);
	}

}
