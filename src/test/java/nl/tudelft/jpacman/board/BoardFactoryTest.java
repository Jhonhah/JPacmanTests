package nl.tudelft.jpacman.board;
import nl.tudelft.jpacman.sprite.PacManSprites;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardFactoryTest {

    private BoardFactory factory;
    private PacManSprites sprites;

    @BeforeEach
    void setUp() {
        sprites = new PacManSprites();
        factory = new BoardFactory(sprites);
    }

    @Test
    void testCreateGround() {
        Square ground = factory.createGround();

        assertNotNull(ground);
        assertTrue(ground.isAccessibleTo(null));
        assertNotNull(ground.getSprite());
    }

    @Test
    void testCreateWall() {
        Square wall = factory.createWall();

        assertNotNull(wall);
        assertFalse(wall.isAccessibleTo(null));
        assertNotNull(wall.getSprite());
    }

    @Test
    void testCreateBoardWithValidGrid() {
        Square[][] grid = new Square[2][2];
        grid[0][0] = factory.createGround();
        grid[0][1] = factory.createWall();
        grid[1][0] = factory.createWall();
        grid[1][1] = factory.createGround();

        Board board = factory.createBoard(grid);

        assertNotNull(board);
        assertEquals(2, board.getWidth());
        assertEquals(2, board.getHeight());

        for (int x = 0; x < 2; x++) {
            for (int y = 0; y < 2; y++) {
                Square square = board.squareAt(x, y);
                assertNotNull(square);

                for (Direction dir : Direction.values()) {
                    Square neighbor = square.getSquareAt(dir);
                    assertNotNull(neighbor);
                }
            }
        }
    }

    @Test
    void testCreateBoardWithNullGrid() {
        assertThrows(AssertionError.class, () -> factory.createBoard(null));
    }

    @Test
    void testCreateBoardWithNullSquares() {
        Square[][] grid = new Square[2][2];
        grid[0][0] = factory.createGround();
        grid[0][1] = null;
        grid[1][0] = factory.createWall();
        grid[1][1] = factory.createGround();

        assertThrows(AssertionError.class, () -> factory.createBoard(grid));
    }

    @Test
    void testCreateBoardSingleCell() {
        Square[][] grid = new Square[1][1];
        grid[0][0] = factory.createGround();

        Board board = factory.createBoard(grid);

        assertNotNull(board);
        assertEquals(1, board.getWidth());
        assertEquals(1, board.getHeight());

        Square square = board.squareAt(0, 0);

        for (Direction dir : Direction.values()) {
            assertEquals(square, square.getSquareAt(dir));
        }
    }

    @Test
    void testCreateBoardMixedSquares() {
        Square[][] grid = new Square[2][3];
        grid[0][0] = factory.createGround();
        grid[0][1] = factory.createWall();
        grid[0][2] = factory.createGround();
        grid[1][0] = factory.createWall();
        grid[1][1] = factory.createGround();
        grid[1][2] = factory.createWall();

        Board board = factory.createBoard(grid);

        assertNotNull(board);
        assertEquals(2, board.getWidth());
        assertEquals(3, board.getHeight());

        assertTrue(board.squareAt(0, 0).isAccessibleTo(null));
        assertFalse(board.squareAt(0, 1).isAccessibleTo(null));
        assertTrue(board.squareAt(0, 2).isAccessibleTo(null));
        assertFalse(board.squareAt(1, 0).isAccessibleTo(null));
        assertTrue(board.squareAt(1, 1).isAccessibleTo(null));
        assertFalse(board.squareAt(1, 2).isAccessibleTo(null));
    }

    @Test
    void testCreateBoardEmptyGrid() {
        Square[][] grid = new Square[0][0];

        Board board = factory.createBoard(grid);

        assertNotNull(board);
        assertEquals(0, board.getWidth());
        assertEquals(0, board.getHeight());
    }
}