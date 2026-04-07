package nl.tudelft.jpacman.sprite;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link ImageSprite}.
 *
 * These tests verify:
 * - width and height come from the underlying image;
 * - drawing does not fail;
 * - valid splits return a non-empty sprite of the expected size;
 * - invalid splits return an EmptySprite.
 */
class ImageSpriteTest {

    /**
     * Base image used by the sprite under test.
     */
    private BufferedImage image;

    /**
     * Sprite under test.
     */
    private ImageSprite sprite;

    /**
     * Creates a fresh image-backed sprite before each test.
     */
    @BeforeEach
    void setUp() {
        image = new BufferedImage(16, 12, BufferedImage.TYPE_INT_ARGB);
        sprite = new ImageSprite(image);
    }

    /**
     * Verifies that the sprite width matches the source image width.
     */
    @Test
    void widthMatchesSourceImage() {
        assertEquals(16, sprite.getWidth());
    }

    /**
     * Verifies that the sprite height matches the source image height.
     */
    @Test
    void heightMatchesSourceImage() {
        assertEquals(12, sprite.getHeight());
    }

    /**
     * Verifies that drawing the sprite does not throw an exception.
     */
    @Test
    void drawDoesNotThrowException() {
        BufferedImage target = new BufferedImage(30, 30, BufferedImage.TYPE_INT_ARGB);
        Graphics graphics = target.getGraphics();

        assertDoesNotThrow(() -> sprite.draw(graphics, 0, 0, 10, 10));
    }

    /**
     * Verifies that a valid split returns a non-empty sprite
     * with the requested dimensions.
     */
    @Test
    void validSplitReturnsSpriteWithExpectedDimensions() {
        Sprite result = sprite.split(0, 0, 8, 6);

        assertTrue(!(result instanceof EmptySprite));
        assertEquals(8, result.getWidth());
        assertEquals(6, result.getHeight());
    }

    /**
     * Verifies that an out-of-bounds split returns an EmptySprite.
     */
    @Test
    void invalidSplitReturnsEmptySprite() {
        Sprite result = sprite.split(20, 20, 5, 5);

        assertTrue(result instanceof EmptySprite);
    }
}