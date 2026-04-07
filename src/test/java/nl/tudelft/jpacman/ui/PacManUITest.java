package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.awt.Container;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.game.Game;
import nl.tudelft.jpacman.level.Level;

/**
 * Unit tests for {@link PacManUI}.
 *
 * These tests verify:
 * - the UI can be constructed successfully;
 * - the frame title is correct;
 * - the content pane is populated with components.
 */
class PacManUITest {

    /**
     * Mocked game used to construct the UI.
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
     * Button mappings supplied to the UI.
     */
    private Map<String, Action> buttons;

    /**
     * Key mappings supplied to the UI.
     */
    private Map<Integer, Action> keyMappings;

    /**
     * Creates fresh test data before each test.
     */
    @BeforeEach
    void setUp() {
        game = mock(Game.class);
        level = mock(Level.class);
        board = mock(Board.class);

        when(game.getLevel()).thenReturn(level);
        when(level.getBoard()).thenReturn(board);
        when(game.getPlayers()).thenReturn(new ArrayList<>());

        when(board.getWidth()).thenReturn(1);
        when(board.getHeight()).thenReturn(1);

        buttons = new HashMap<>();
        keyMappings = new HashMap<>();
    }

    /**
     * Verifies that the UI can be constructed successfully.
     */
    @Test
    void constructorCreatesUiSuccessfully() {
        PacManUI ui = new PacManUI(game, buttons, keyMappings, null);

        assertNotNull(ui);
        ui.dispose();
    }

    /**
     * Verifies that the frame title is set correctly.
     */
    @Test
    void frameTitleIsJpacman() {
        PacManUI ui = new PacManUI(game, buttons, keyMappings, null);

        assertEquals("JPacman", ui.getTitle());
        ui.dispose();
    }

    /**
     * Verifies that the content pane contains UI components after construction.
     */
    @Test
    void contentPaneIsPopulated() {
        PacManUI ui = new PacManUI(game, buttons, keyMappings, null);

        Container contentPane = ui.getContentPane();

        assertNotNull(contentPane);
        assertEquals(3, contentPane.getComponentCount());

        ui.dispose();
    }
}