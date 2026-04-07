package nl.tudelft.jpacman.board;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class SquareTest {

    private BasicSquare square;
    private BasicUnit unit1;
    private BasicUnit unit2;
    private BasicUnit unit3;

    @BeforeEach
    void setUp() {
        square = new BasicSquare();
        unit1 = new BasicUnit();
        unit2 = new BasicUnit();
        unit3 = new BasicUnit();
    }

    @Test
    void testSquareConstructor() {
        assertNotNull(square);
        assertTrue(square.getOccupants().isEmpty());
    }

    @Test
    void testLinkAndGetSquareAt() {
        BasicSquare neighbor = new BasicSquare();

        square.link(neighbor, Direction.NORTH);

        assertEquals(neighbor, square.getSquareAt(Direction.NORTH));
        assertNull(square.getSquareAt(Direction.SOUTH));
        assertNull(square.getSquareAt(Direction.EAST));
        assertNull(square.getSquareAt(Direction.WEST));
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void testLinkInAllDirections(Direction direction) {
        BasicSquare neighbor = new BasicSquare();

        square.link(neighbor, direction);

        assertEquals(neighbor, square.getSquareAt(direction));
    }

    @Test
    void testPutOccupant() {
        square.put(unit1);

        assertEquals(1, square.getOccupants().size());
        assertTrue(square.getOccupants().contains(unit1));
    }

    @Test
    void testPutNullOccupant() {
        assertThrows(AssertionError.class, () -> square.put(null));
    }

    @Test
    void testPutDuplicateOccupant() {
        square.put(unit1);
        assertThrows(AssertionError.class, () -> square.put(unit1));
    }

    @Test
    void testRemoveOccupant() {
        square.put(unit1);
        square.remove(unit1);

        assertTrue(square.getOccupants().isEmpty());
    }

    @Test
    void testRemoveNullOccupant() {
        assertThrows(AssertionError.class, () -> square.remove(null));
    }

    @Test
    void testRemoveNonExistentOccupant() {
        square.remove(unit1);
        assertTrue(square.getOccupants().isEmpty());
    }

    @Test
    void testMultipleOccupantsOrder() {
        square.put(unit1);
        square.put(unit2);
        square.put(unit3);

        List<Unit> occupants = square.getOccupants();
        assertEquals(3, occupants.size());
        assertEquals(unit1, occupants.get(0));
        assertEquals(unit2, occupants.get(1));
        assertEquals(unit3, occupants.get(2));
    }

    @Test
    void testSquareInvariantWithValidOccupants() {
        unit1.occupy(square);
        unit2.occupy(square);

        assertTrue(square.invariant());
    }

    @Test
    void testSquareInvariantWithNoOccupants() {
        assertTrue(square.invariant());
    }

    @Test
    void testLinkUpdatesInvariant() {
        BasicSquare neighbor = new BasicSquare();
        square.link(neighbor, Direction.NORTH);

        assertTrue(square.invariant());
    }
}
