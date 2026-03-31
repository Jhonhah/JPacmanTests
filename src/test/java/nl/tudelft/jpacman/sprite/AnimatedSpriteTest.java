package nl.tudelft.jpacman.sprite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link AnimatedSprite}.
 *
 * These tests verify:
 * - the sprite reports the current frame dimensions;
 * - split returns a valid sprite;
 * - restart restores the animation to the first frame;
 * - non-animating sprites keep their current frame.
 */
class AnimatedSpriteTest {

    /**
     * First frame used in the animation.
     */
    private Sprite frameOne;

    /**
     * Second frame used in the animation.
     */
    private Sprite frameTwo;

    /**
     * Sprite under test.
     */
    private AnimatedSprite animatedSprite;

    /**
     * Creates a fresh animated sprite before each test.
     */
    @BeforeEach
    void setUp() {
        frameOne = createImageSprite(8, 10);
        frameTwo = createImageSprite(12, 14);

        Sprite[] frames = {frameOne, frameTwo};

        animatedSprite = new AnimatedSprite(frames, 1000, true, false);
    }

    /**
     * Verifies that width comes from the current frame.
     */
    @Test
    void getWidthUsesCurrentFrameWidth() {
        assertEquals(8, animatedSprite.getWidth());
    }

    /**
     * Verifies that height comes from the current frame.
     */
    @Test
    void getHeightUsesCurrentFrameHeight() {
        assertEquals(10, animatedSprite.getHeight());
    }

    /**
     * Verifies that split returns a sprite and does not fail.
     */
    @Test
    void splitReturnsValidSprite() {
        Sprite result = animatedSprite.split(0, 0, 4, 4);

        assertNotNull(result);
    }

    /**
     * Verifies that restart restores the first frame after animation has advanced.
     *
     * @throws InterruptedException if the sleep is interrupted.
     */
    @Test
    void restartReturnsToFirstFrame() throws InterruptedException {
        AnimatedSprite sprite = new AnimatedSprite(
                new Sprite[]{createImageSprite(8, 10), createImageSprite(12, 14)},
                1,
                true,
                true
        );

        Thread.sleep(5);
        sprite.draw(createGraphics(), 0, 0, 5, 5);

        sprite.restart();

        assertEquals(8, sprite.getWidth());
        assertEquals(10, sprite.getHeight());
    }

    /**
     * Verifies that a non-animating sprite remains on its current frame.
     */
    @Test
    void nonAnimatingSpriteKeepsFirstFrame() {
        assertEquals(8, animatedSprite.getWidth());
        assertEquals(10, animatedSprite.getHeight());
    }

    /**
     * Creates a simple image-backed sprite with the given dimensions.
     *
     * @param width the image width.
     * @param height the image height.
     * @return a sprite backed by a buffered image.
     */
    private Sprite createImageSprite(int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        return new ImageSprite(image);
    }

    /**
     * Creates a graphics context for draw calls in tests.
     *
     * @return graphics object backed by an in-memory image.
     */
    private Graphics createGraphics() {
        BufferedImage image = new BufferedImage(20, 20, BufferedImage.TYPE_INT_ARGB);
        return image.getGraphics();
    }
}