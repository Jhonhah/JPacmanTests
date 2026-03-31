package nl.tudelft.jpacman.sprite;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link EmptySprite}.
 *
 * These tests verify the documented behavior of an empty sprite:
 * - it has no width;
 * - it has no height;
 * - splitting it returns another empty sprite;
 * - drawing it should safely do nothing.
 */
class EmptySpriteTest {

    /**
     * The sprite under test.
     */
    private EmptySprite sprite;

    /**
     * Creates a fresh EmptySprite before each test.
     */
    @BeforeEach
    void setUp() {
        sprite = new EmptySprite();
    }

    /**
     * Verifies that an empty sprite reports width 0.
     */
    @Test
    void widthIsZero() {
        assertEquals(0, sprite.getWidth());
    }

    /**
     * Verifies that an empty sprite reports height 0.
     */
    @Test
    void heightIsZero() {
        assertEquals(0, sprite.getHeight());
    }

    /**
     * Verifies that splitting an empty sprite returns another empty sprite.
     */
    @Test
    void splitReturnsEmptySprite() {
        Sprite result = sprite.split(0, 0, 10, 10);

        assertTrue(result instanceof EmptySprite);
    }

    /**
     * Verifies that drawing an empty sprite does not throw an exception.
     */
    @Test
    void drawDoesNotThrowException() {
        BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
        Graphics graphics = image.getGraphics();

        assertDoesNotThrow(() -> sprite.draw(graphics, 0, 0, 10, 10));
    }
}