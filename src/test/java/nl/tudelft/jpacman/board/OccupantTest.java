package nl.tudelft.jpacman.board;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test suite to confirm that {@link Unit}s correctly (de)occupy squares.
 *
 * @author Jeroen Roosen
 *
 */
class OccupantTest {

    private Unit unit;

    @BeforeEach
    void setUp() {
        unit = new BasicUnit();
    }

    @Test
    void noStartSquare() {
        assertFalse(unit.hasSquare());
    }

    @Test
    void testOccupy() {
        BasicSquare square = new BasicSquare();
        unit.occupy(square);

        assertTrue(unit.hasSquare());
        assertEquals(unit.getSquare(), square);
        assertTrue(square.getOccupants().contains(unit));
    }

    @Test
    void testReoccupy() {
        BasicSquare square1 = new BasicSquare();
        BasicSquare square2 = new BasicSquare();

        unit.occupy(square1);
        assertEquals(unit.getSquare(), square1);
        assertTrue(square1.getOccupants().contains(unit));
        assertFalse(square2.getOccupants().contains(unit));

        unit.occupy(square2);
        assertEquals(unit.getSquare(), square2);
        assertTrue(square2.getOccupants().contains(unit));
        assertFalse(square1.getOccupants().contains(unit));
    }

    @Test
    void testLeaveSquare() {
        BasicSquare square = new BasicSquare();
        unit.occupy(square);

        assertTrue(unit.hasSquare());

        unit.leaveSquare();

        assertFalse(unit.hasSquare());
        assertFalse(square.getOccupants().contains(unit));
    }

    @Test
    void testDirectionManagement() {
        assertEquals(unit.getDirection(), Direction.EAST);

        unit.setDirection(Direction.NORTH);
        assertEquals(unit.getDirection(), Direction.NORTH);

        unit.setDirection(Direction.SOUTH);
        assertEquals(unit.getDirection(), Direction.SOUTH);

        unit.setDirection(Direction.WEST);
        assertEquals(unit.getDirection(), Direction.WEST);

        unit.setDirection(Direction.EAST);
        assertEquals(unit.getDirection(), Direction.EAST);
    }

    @Test
    void testUnitSquareInvariant() {
        BasicSquare square = new BasicSquare();

        assertFalse(unit.hasSquare());

        unit.occupy(square);
        assertTrue(unit.hasSquare());
        assertTrue(square.getOccupants().contains(unit));

        unit.leaveSquare();
        assertFalse(unit.hasSquare());
        assertFalse(square.getOccupants().contains(unit));
    }
}