package nl.tudelft.jpacman.points;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link PointCalculatorLoader}.
 *
 * These tests verify that:
 * - the loader returns a non-null point calculator;
 * - the default calculator loaded is a DefaultPointCalculator;
 * - repeated calls to the loader still return usable calculator instances.
 */
class PointCalculatorLoaderTest {

    /**
     * Loader under test.
     */
    private PointCalculatorLoader loader;

    /**
     * Creates a fresh loader before each test.
     */
    @BeforeEach
    void setUp() {
        loader = new PointCalculatorLoader();
    }

    /**
     * Verifies that loading a point calculator returns a non-null object.
     */
    @Test
    void loadReturnsNonNullCalculator() {
        PointCalculator calculator = loader.load();

        assertNotNull(calculator);
    }

    /**
     * Verifies that the default calculator loaded is a DefaultPointCalculator.
     */
    @Test
    void loadReturnsDefaultPointCalculator() {
        PointCalculator calculator = loader.load();

        assertTrue(calculator instanceof DefaultPointCalculator);
    }

    /**
     * Verifies that repeated calls return usable calculator instances.
     */
    @Test
    void repeatedLoadsReturnUsableCalculatorInstances() {
        PointCalculator first = loader.load();
        PointCalculator second = loader.load();

        assertNotNull(first);
        assertNotNull(second);
        assertTrue(first instanceof DefaultPointCalculator);
        assertTrue(second instanceof DefaultPointCalculator);
    }
}