package nl.tudelft.jpacman.board;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * A very simple (and not particularly useful)
 * test class to have a starting point where to put tests.
 *
 * @author Arie van Deursen
 */
public class DirectionTest {

    @Test
    void testNorth() {
        Direction north = Direction.valueOf("NORTH");
        assertEquals(-1, north.getDeltaY());
    }

    @Test
    void testSouth() {
        Direction south = Direction.valueOf("SOUTH");
        assertEquals(1, south.getDeltaY());
    }

    @Test
    void testEast() {
        Direction east = Direction.valueOf("EAST");
        assertEquals(1, east.getDeltaX());
    }

    @Test
    void testWest() {
        Direction west = Direction.valueOf("WEST");
        assertEquals(-1, west.getDeltaX());
    }

    @Test
    void testDeltaXY() {
        assertEquals(0, Direction.NORTH.getDeltaX());
        assertEquals(-1, Direction.NORTH.getDeltaY());
        assertEquals(0, Direction.SOUTH.getDeltaX());
        assertEquals(1, Direction.SOUTH.getDeltaY());
        assertEquals(1, Direction.EAST.getDeltaX());
        assertEquals(0, Direction.EAST.getDeltaY());
        assertEquals(-1, Direction.WEST.getDeltaX());
        assertEquals(0, Direction.WEST.getDeltaY());
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void testDirectionHasValidDeltas(Direction direction) {
        assertTrue(direction.getDeltaX() >= -1 && direction.getDeltaX() <= 1);
        assertTrue(direction.getDeltaY() >= -1 && direction.getDeltaY() <= 1);
        assertTrue(direction.getDeltaX() != 0 || direction.getDeltaY() != 0);
    }
}