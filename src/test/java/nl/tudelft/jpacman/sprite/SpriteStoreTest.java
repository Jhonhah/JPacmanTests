package nl.tudelft.jpacman.sprite;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link SpriteStore}.
 *
 * These tests verify:
 * - sprite loading from resources;
 * - caching behavior (same resource returns same object);
 * - exception handling for invalid resources;
 * - creation of animated sprites.
 */
class SpriteStoreTest {

    /**
     * Store under test.
     */
    private SpriteStore store;

    /**
     * Sets up a fresh SpriteStore before each test.
     */
    @BeforeEach
    void setUp() {
        store = new SpriteStore();
    }

    /**
     * Verifies that a valid sprite resource can be loaded.
     */
    @Test
    void loadValidSpriteReturnsNonNull() throws IOException {
        Sprite sprite = store.loadSprite("/sprite/pacman.png");

        assertNotNull(sprite);
    }

    /**
     * Verifies that loading the same resource twice returns the same object (caching).
     */
    @Test
    void loadSameSpriteReturnsCachedInstance() throws IOException {
        Sprite first = store.loadSprite("/sprite/pacman.png");
        Sprite second = store.loadSprite("/sprite/pacman.png");

        assertSame(first, second);
    }

    /**
     * Verifies that loading an invalid resource throws an exception.
     */
    @Test
    void loadInvalidSpriteThrowsException() {
        assertThrows(IOException.class, () -> {
            store.loadSprite("/sprite/does_not_exist.png");
        });
    }

    /**
     * Verifies that an animated sprite can be created from a base sprite.
     */
    @Test
    void createAnimatedSpriteReturnsValidObject() throws IOException {
        Sprite base = store.loadSprite("/sprite/pacman.png");

        AnimatedSprite animation = store.createAnimatedSprite(base, 2, 100, true);

        assertNotNull(animation);
    }
}