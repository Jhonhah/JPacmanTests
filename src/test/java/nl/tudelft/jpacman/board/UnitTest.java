package nl.tudelft.jpacman.board;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

class UnitTest {

    private BasicUnit unit;
    private BasicUnit unit2;
    private BasicSquare square1;
    private BasicSquare square2;
    private BasicSquare square3;

    @BeforeEach
    void setUp() {
        unit = new BasicUnit();
        unit2 = new BasicUnit();
        square1 = new BasicSquare();
        square2 = new BasicSquare();
        square3 = new BasicSquare();
    }

    @Test
    void testUnitConstructor() {
        assertFalse(unit.hasSquare());
        assertEquals(Direction.EAST, unit.getDirection());
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void testSetDirection(Direction direction) {
        unit.setDirection(direction);
        assertEquals(direction, unit.getDirection());
    }

    @Test
    void testOccupySquare() {
        unit.occupy(square1);

        assertTrue(unit.hasSquare());
        assertEquals(square1, unit.getSquare());
        assertTrue(square1.getOccupants().contains(unit));
    }

    @Test
    void testOccupyNullSquare() {
        assertThrows(AssertionError.class, () -> unit.occupy(null));
    }

    @Test
    void testReoccupyDifferentSquare() {
        unit.occupy(square1);
        unit.occupy(square2);

        assertEquals(square2, unit.getSquare());
        assertFalse(square1.getOccupants().contains(unit));
        assertTrue(square2.getOccupants().contains(unit));
    }

    @Test
    void testReoccupySameSquare() {
        unit.occupy(square1);
        unit.occupy(square1);

        assertEquals(square1, unit.getSquare());
        assertEquals(1, square1.getOccupants().size());
        assertTrue(square1.getOccupants().contains(unit));
    }

    @Test
    void testLeaveSquare() {
        unit.occupy(square1);
        unit.leaveSquare();

        assertFalse(unit.hasSquare());
        assertFalse(square1.getOccupants().contains(unit));
    }

    @Test
    void testLeaveSquareWhenNotOccupying() {
        unit.leaveSquare();
        assertFalse(unit.hasSquare());
    }

    @Test
    void testSquaresAheadOfZero() {
        unit.occupy(square1);
        assertEquals(square1, unit.squaresAheadOf(0));
    }

    @Test
    void testSquaresAheadOfOne() {
        square1.link(square2, Direction.NORTH);
        unit.occupy(square1);
        unit.setDirection(Direction.NORTH);

        assertEquals(square2, unit.squaresAheadOf(1));
    }

    @Test
    void testSquaresAheadOfMultiple() {
        square1.link(square2, Direction.EAST);
        square2.link(square3, Direction.EAST);
        unit.occupy(square1);
        unit.setDirection(Direction.EAST);

        assertEquals(square3, unit.squaresAheadOf(2));
    }

    @Test
    void testSquaresAheadOfWithoutSquare() {
        assertThrows(AssertionError.class, () -> unit.squaresAheadOf(1));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 5, 6, 9})
    void testSquaresAheadOfVariousDistances(int distance) {
        setupLinearPath(distance);
        unit.occupy(square1);
        unit.setDirection(Direction.EAST);

        Square expected = getSquareAtDistance(distance);
        assertEquals(expected, unit.squaresAheadOf(distance-1));
    }

    private void setupLinearPath(int length) {
        BasicSquare current = square1;
        for (int i = 1; i < length; i++) {
            BasicSquare next = new BasicSquare();
            current.link(next, Direction.EAST);
            current = next;
        }
    }

    private Square getSquareAtDistance(int distance) {
        Square current = square1;
        for (int i = 0; i < distance; i++) {
            Square next = current.getSquareAt(Direction.EAST);
            if (next == null){
                return current;
            }
            current = next;
        }
        return current;
    }

    @Test
    void testSquaresAheadOfWrapping() {
        square1.link(square2, Direction.EAST);
        square2.link(square1, Direction.EAST);

        unit.occupy(square1);
        unit.setDirection(Direction.EAST);

        assertEquals(square2, unit.squaresAheadOf(1));
        assertEquals(square1, unit.squaresAheadOf(2));
        assertEquals(square2, unit.squaresAheadOf(3));
    }

    @Test
    void testUnitInvariantWhenNotOccupying() {
        assertTrue(unit.invariant());
    }

    @Test
    void testUnitInvariantWhenOccupying() {
        unit.occupy(square1);
        assertTrue(unit.invariant());
    }

    @Test
    void testGetSquareWithoutOccupying() {
        assertThrows(AssertionError.class, () -> unit.getSquare());
    }

    @Test
    void testMultipleUnitsOnSameSquare() {
        unit.occupy(square1);
        unit2.occupy(square1);

        assertEquals(square1, unit.getSquare());
        assertEquals(square1, unit2.getSquare());
        assertEquals(2, square1.getOccupants().size());
        assertTrue(square1.getOccupants().contains(unit));
        assertTrue(square1.getOccupants().contains(unit2));
    }

    @Test
    void testUnitMovementSequence() {
        square1.link(square2, Direction.NORTH);
        square2.link(square3, Direction.NORTH);

        unit.occupy(square1);
        unit.setDirection(Direction.NORTH);

        unit.occupy(unit.squaresAheadOf(1));
        assertEquals(square2, unit.getSquare());

        unit.occupy(unit.squaresAheadOf(1));
        assertEquals(square3, unit.getSquare());
    }

    @Test
    void testUnitInvariantWithBrokenSquare() {
        unit.occupy(square1);
        square1.remove(unit);

        assertFalse(unit.invariant());
    }

    @Test
    void testSquaresAheadOfWithNullNeighbor() {
        unit.occupy(square1);
        unit.setDirection(Direction.NORTH);

        assertNull(unit.squaresAheadOf(1));
    }
}