package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.swing.JLabel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.EmptySprite;
import nl.tudelft.jpacman.sprite.Sprite;

/**
 * Unit tests for {@link ScorePanel}.
 *
 * These tests verify:
 * - score text is refreshed correctly for a living player;
 * - dead players show the death message prefix;
 * - a custom score formatter is used when provided.
 */
class ScorePanelTest {

    /**
     * Player used in the tests.
     */
    private TestPlayer player;

    /**
     * Panel under test.
     */
    private ScorePanel scorePanel;

    /**
     * Creates a fresh player and score panel before each test.
     */
    @BeforeEach
    void setUp() {
        player = new TestPlayer();
        scorePanel = new ScorePanel(List.of(player));
    }

    /**
     * Verifies that refresh displays the player's score for a living player.
     */
    @Test
    void refreshShowsScoreForLivingPlayer() {
        player.addPoints(7);

        scorePanel.refresh();

        JLabel scoreLabel = getScoreLabel();
        assertEquals("Score:   7", scoreLabel.getText());
    }

    /**
     * Verifies that refresh prefixes the death message for a dead player.
     */
    @Test
    void refreshShowsDeathMessageForDeadPlayer() {
        player.addPoints(5);
        player.setAlive(false);

        scorePanel.refresh();

        JLabel scoreLabel = getScoreLabel();
        assertEquals("You died. Score:   5", scoreLabel.getText());
    }

    /**
     * Verifies that a custom score formatter is used during refresh.
     */
    @Test
    void refreshUsesCustomScoreFormatter() {
        player.addPoints(12);
        scorePanel.setScoreFormatter(p -> "Points = " + p.getScore());

        scorePanel.refresh();

        JLabel scoreLabel = getScoreLabel();
        assertEquals("Points = 12", scoreLabel.getText());
    }

    /**
     * Returns the score label for the single player in this panel.
     *
     * The ScorePanel layout adds:
     * component 0 -> "Player 1" label
     * component 1 -> score label
     *
     * @return the JLabel containing the player's score text.
     */
    private JLabel getScoreLabel() {
        return (JLabel) scorePanel.getComponent(1);
    }

    /**
     * Minimal concrete Player implementation for testing ScorePanel.
     */
    private static class TestPlayer extends Player {

        /**
         * Creates a test player with simple empty sprites.
         */
        TestPlayer() {
            super(createSpriteMap(), createDeathSprite());
        }

        /**
         * Creates a sprite map containing an empty sprite for each direction.
         *
         * @return sprite map for the player.
         */
        private static Map<Direction, Sprite> createSpriteMap() {
            Sprite sprite = new EmptySprite();
            return Map.of(
                    Direction.NORTH, sprite,
                    Direction.SOUTH, sprite,
                    Direction.EAST, sprite,
                    Direction.WEST, sprite
            );
        }

        /**
         * Creates a simple non-looping animated death sprite for tests.
         *
         * @return death animation sprite.
         */
        private static AnimatedSprite createDeathSprite() {
            Sprite[] frames = { new EmptySprite() };
            return new AnimatedSprite(frames, 1, false);
        }
    }
}