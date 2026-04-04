package nl.tudelft.jpacman.points;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.level.Pellet;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.EmptySprite;
import nl.tudelft.jpacman.sprite.Sprite;

/**
 * Unit tests for {@link DefaultPointCalculator}.
 *
 * These tests verify that:
 * - consuming a pellet adds its value to the player's score;
 * - colliding with a ghost does not change the score;
 * - moving Pac-Man does not change the score.
 */
class DefaultPointCalculatorTest {

    /**
     * Calculator under test.
     */
    private DefaultPointCalculator calculator;

    /**
     * Player used in the tests.
     */
    private TestPlayer player;

    /**
     * Creates a fresh calculator and player before each test.
     */
    @BeforeEach
    void setUp() {
        calculator = new DefaultPointCalculator();
        player = new TestPlayer();
    }

    /**
     * Verifies that consuming a pellet adds the pellet value to the player's score.
     */
    @Test
    void consumedPelletAddsPelletValueToScore() {
        Pellet pellet = new Pellet(5, new EmptySprite());

        calculator.consumedAPellet(player, pellet);

        assertEquals(5, player.getScore());
    }

    /**
     * Verifies that colliding with a ghost does not change the player's score.
     */
    @Test
    void collidingWithGhostDoesNotChangeScore() {
        player.addPoints(7);

        calculator.collidedWithAGhost(player, null);

        assertEquals(7, player.getScore());
    }

    /**
     * Verifies that moving Pac-Man does not change the player's score.
     */
    @Test
    void movingPacmanDoesNotChangeScore() {
        player.addPoints(3);

        calculator.pacmanMoved(player, Direction.NORTH);

        assertEquals(3, player.getScore());
    }

    //Added this test for edge-case testing...
    @Test
    void consumingMultiplePelletsAccumulatesScore() {
        Pellet first = new Pellet(2, new EmptySprite());
        Pellet second = new Pellet(4, new EmptySprite());

        calculator.consumedAPellet(player, first);
        calculator.consumedAPellet(player, second);

        assertEquals(6, player.getScore());
    }

    /**
     * Minimal concrete Player implementation for point calculator tests.
     */
    private static class TestPlayer extends Player {

        TestPlayer() {
            super(createSpriteMap(), createDeathSprite());
        }

        private static Map<Direction, Sprite> createSpriteMap() {
            Sprite sprite = new EmptySprite();
            return Map.of(
                    Direction.NORTH, sprite,
                    Direction.SOUTH, sprite,
                    Direction.EAST, sprite,
                    Direction.WEST, sprite
            );
        }

        private static AnimatedSprite createDeathSprite() {
            Sprite[] frames = {new EmptySprite()};
            return new AnimatedSprite(frames, 1, false);
        }
    }
}