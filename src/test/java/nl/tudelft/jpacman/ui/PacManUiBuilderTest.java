package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.awt.event.KeyEvent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link PacManUiBuilder}.
 *
 * These tests verify:
 * - builder methods return the same instance (method chaining);
 * - configuration methods behave consistently.
 */
class PacManUiBuilderTest {

    /**
     * Builder under test.
     */
    private PacManUiBuilder builder;

    /**
     * Set up a fresh builder before each test.
     */
    @BeforeEach
    void setUp() {
        builder = new PacManUiBuilder();
    }

    /**
     * Verifies that addKey returns the same builder instance.
     */
    @Test
    void addKeyReturnsSameBuilder() {
        PacManUiBuilder result = builder.addKey(KeyEvent.VK_UP, () -> { });

        assertSame(builder, result);
    }

    /**
     * Verifies that addButton returns the same builder instance.
     */
    @Test
    void addButtonReturnsSameBuilder() {
        PacManUiBuilder result = builder.addButton("Test", () -> { });

        assertSame(builder, result);
    }

    /**
     * Verifies that enabling default buttons returns the same builder.
     */
    @Test
    void withDefaultButtonsReturnsSameBuilder() {
        PacManUiBuilder result = builder.withDefaultButtons();

        assertSame(builder, result);
    }
}