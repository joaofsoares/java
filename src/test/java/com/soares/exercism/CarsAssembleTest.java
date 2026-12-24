package com.soares.exercism;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CarsAssembleTest {

	private static CarsAssemble carsAssemble;

	@BeforeAll
	public static void setUp() {
		carsAssemble = new CarsAssemble();
	}

	@Test
	public void testCalculationPerHour() {
		var actual = carsAssemble.productionRatePerHour(6);
		assertEquals(1193.4, actual);

		actual = carsAssemble.productionRatePerHour(1);
		assertEquals(221.0, actual);

		actual = carsAssemble.productionRatePerHour(4);
		assertEquals(884.0, actual);
	}

	@Test
	public void testCalculationPerMinute() {
		final var actual = carsAssemble.workingItemsPerMinute(6);
		assertEquals(19, actual);
	}

}
