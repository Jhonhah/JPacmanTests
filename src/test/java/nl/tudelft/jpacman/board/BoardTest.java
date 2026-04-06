package nl.tudelft.jpacman.board;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardTest {

    private Square[][] grid;
    private Board board;

    @BeforeEach
    void setUp() {
        grid = new BasicSquare[6][7];
        for (int x = 0; x < 6; x++) {
            for (int y = 0; y < 7; y++) {
                grid[x][y] = new BasicSquare();
            }
        }
        board = new Board(grid);
    }

    @Test
    void testBoardDimensions() {
        assertEquals(6, board.getWidth());
        assertEquals(7, board.getHeight());
    }

    @Test
    void testSquareAt() {
        Square square = board.squareAt(0, 0);
        assertEquals(grid[0][0], square);

        Square square2 = board.squareAt(3, 2);
        assertEquals(grid[3][2], square2);

        Square square3 = board.squareAt(5, 6);
        assertEquals(grid[5][6], square3);
    }

    @Test
    void testWithinBorders() {
        assertTrue(board.withinBorders(0, 0));
        assertTrue(board.withinBorders(3, 2));
        assertTrue(board.withinBorders(1, 1));

        assertTrue(board.withinBorders(0, 1));
        assertTrue(board.withinBorders(3, 0));
        assertTrue(board.withinBorders(1, 0));
    }

    @Test
    void testWithinBordersInvalid() {
        assertFalse(board.withinBorders(-1, 0));
        assertFalse(board.withinBorders(0, -1));
        assertFalse(board.withinBorders(-1, -1));

        assertFalse(board.withinBorders(8, 0));
        assertFalse(board.withinBorders(0, 7));
        assertFalse(board.withinBorders(7, 8));
    }

    @Test
    void testWithinBordersExactBoundaries() {
        assertTrue(board.withinBorders(5, 6));
        assertTrue(board.withinBorders(0, 6));
        assertTrue(board.withinBorders(5, 0));
        assertTrue(board.withinBorders(0, 0));

        assertFalse(board.withinBorders(6, 6));
        assertFalse(board.withinBorders(7, 7));
        assertFalse(board.withinBorders(6, 7));
    }

    @Test
    void testSquareAtOutOfBounds() {
        assertThrows(AssertionError.class, () -> board.squareAt(-1, 0));
        assertThrows(AssertionError.class, () -> board.squareAt(0, -1));
        assertThrows(AssertionError.class, () -> board.squareAt(6, 0));
        assertThrows(AssertionError.class, () -> board.squareAt(0, 7));
        assertThrows(AssertionError.class, () -> board.squareAt(6, 7));
    }

    @Test
    void testEmptyBoard() {
        Square[][] emptyGrid = new BasicSquare[0][0];
        Board emptyBoard = new Board(emptyGrid);
        assertEquals(0, emptyBoard.getWidth());
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> emptyBoard.getHeight());
    }

    @Test
    void testMinimumBoard() {
        Square[][] minGrid = new BasicSquare[1][1];
        minGrid[0][0] = new BasicSquare();
        Board minBoard = new Board(minGrid);

        assertEquals(1, minBoard.getWidth());
        assertEquals(1, minBoard.getHeight());
        assertEquals(minGrid[0][0], minBoard.squareAt(0, 0));
        assertTrue(minBoard.withinBorders(0, 0));
        assertFalse(minBoard.withinBorders(1, 0));
        assertFalse(minBoard.withinBorders(0, 1));
    }

    @Test
    void testConstructorWithNull() {
        assertThrows(AssertionError.class, () -> new Board(null));
    }

    @Test
    void testBoardInvariant() {
        Square[][] validGrid = new BasicSquare[2][2];
        validGrid[0][0] = new BasicSquare();
        validGrid[0][1] = new BasicSquare();
        validGrid[1][0] = new BasicSquare();
        validGrid[1][1] = new BasicSquare();

        Board validBoard = new Board(validGrid);
        assertEquals(2, validBoard.getWidth());
        assertEquals(2, validBoard.getHeight());
    }

    @Test
    void testBoardInvariantViolation() {
        Square[][] invalidGrid = new BasicSquare[2][2];
        invalidGrid[0][0] = new BasicSquare();
        invalidGrid[0][1] = null;
        invalidGrid[1][0] = new BasicSquare();
        invalidGrid[1][1] = new BasicSquare();

        assertThrows(AssertionError.class, () -> new Board(invalidGrid));
    }
}