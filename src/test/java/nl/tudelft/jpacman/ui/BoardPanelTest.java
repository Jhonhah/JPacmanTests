package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.board.Unit;
import nl.tudelft.jpacman.game.Game;
import nl.tudelft.jpacman.level.Level;
import nl.tudelft.jpacman.sprite.Sprite;

/**
 * Unit tests for {@link BoardPanel}.
 *
 * These tests verify:
 * - the panel size is based on board dimensions;
 * - painting the panel renders square and unit sprites without failing.
 */
class BoardPanelTest {

    /**
     * Mocked game used by the panel.
     */
    private Game game;

    /**
     * Mocked level returned by the game.
     */
    private Level level;

    /**
     * Mocked board returned by the level.
     */
    private Board board;

    /**
     * Creates fresh mocks before each test.
     */
    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        level = mock(Level.class);
        board = mock(Board.class);

        when(game.getLevel()).thenReturn(level);
        when(level.getBoard()).thenReturn(board);
    }

    /**
     * Verifies that the constructor sets preferred and minimum size
     * using board width and height multiplied by 16.
     */
    @Test
    void constructorSetsPanelSizeFromBoardDimensions() {
        when(board.getWidth()).thenReturn(3);
        when(board.getHeight()).thenReturn(4);

        BoardPanel panel = new BoardPanel(game);

        Dimension expected = new Dimension(48, 64);
        assertEquals(expected, panel.getPreferredSize());
        assertEquals(expected, panel.getMinimumSize());
    }

    /**
     * Verifies that painting the panel draws both the square sprite
     * and an occupant sprite.
     */
    @Test
    void paintRendersSquareAndOccupantSprites() {
        when(board.getWidth()).thenReturn(1);
        when(board.getHeight()).thenReturn(1);

        Square square = mock(Square.class);
        Sprite squareSprite = mock(Sprite.class);
        Unit unit = mock(Unit.class);
        Sprite unitSprite = mock(Sprite.class);

        when(board.squareAt(0, 0)).thenReturn(square);
        when(square.getSprite()).thenReturn(squareSprite);
        when(square.getOccupants()).thenReturn(List.of(unit));
        when(unit.getSprite()).thenReturn(unitSprite);

        BoardPanel panel = new BoardPanel(game);
        panel.setSize(16, 16);

        BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
        Graphics graphics = image.getGraphics();

        assertDoesNotThrow(() -> panel.paint(graphics));

        verify(squareSprite, atLeastOnce()).draw(graphics, 0, 0, 16, 16);
        verify(unitSprite, atLeastOnce()).draw(graphics, 0, 0, 16, 16);
    }
}