package nl.tudelft.jpacman.sprite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.npc.ghost.GhostColor;

/**
 * Unit tests for {@link PacManSprites}.
 *
 * These tests verify:
 * - Pacman sprites are returned for all directions;
 * - ghost sprites are returned for all directions;
 * - wall, ground, and pellet sprites are loaded;
 * - the death animation is created successfully.
 */
class PacManSpritesTest {

    /**
     * Sprite store under test.
     */
    private PacManSprites sprites;

    /**
     * Creates a fresh PacManSprites store before each test.
     */
    @BeforeEach
    void setUp() {
        sprites = new PacManSprites();
    }

    /**
     * Verifies that Pacman sprites exist for all directions.
     */
    @Test
    void pacmanSpritesExistForAllDirections() {
        Map<Direction, Sprite> pacmanSprites = sprites.getPacmanSprites();

        assertEquals(4, pacmanSprites.size());
        assertTrue(pacmanSprites.containsKey(Direction.NORTH));
        assertTrue(pacmanSprites.containsKey(Direction.SOUTH));
        assertTrue(pacmanSprites.containsKey(Direction.EAST));
        assertTrue(pacmanSprites.containsKey(Direction.WEST));
    }

    /**
     * Verifies that ghost sprites exist for all directions.
     */
    @Test
    void ghostSpritesExistForAllDirections() {
        Map<Direction, Sprite> ghostSprites = sprites.getGhostSprite(GhostColor.RED);

        assertEquals(4, ghostSprites.size());
        assertTrue(ghostSprites.containsKey(Direction.NORTH));
        assertTrue(ghostSprites.containsKey(Direction.SOUTH));
        assertTrue(ghostSprites.containsKey(Direction.EAST));
        assertTrue(ghostSprites.containsKey(Direction.WEST));
    }

    /**
     * Verifies that the death animation is created successfully.
     */
    @Test
    void deathAnimationIsCreated() {
        AnimatedSprite deathAnimation = sprites.getPacManDeathAnimation();

        assertNotNull(deathAnimation);
    }

    /**
     * Verifies that the wall sprite is loaded.
     */
    @Test
    void wallSpriteIsLoaded() {
        Sprite wall = sprites.getWallSprite();

        assertNotNull(wall);
    }

    /**
     * Verifies that the ground sprite is loaded.
     */
    @Test
    void groundSpriteIsLoaded() {
        Sprite ground = sprites.getGroundSprite();

        assertNotNull(ground);
    }

    /**
     * Verifies that the pellet sprite is loaded.
     */
    @Test
    void pelletSpriteIsLoaded() {
        Sprite pellet = sprites.getPelletSprite();

        assertNotNull(pellet);
    }
}