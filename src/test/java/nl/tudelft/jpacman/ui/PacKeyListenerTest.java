package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Component;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link PacKeyListener}.
 *
 * These tests verify:
 * - mapped keys trigger their associated action;
 * - unmapped keys do nothing.
 */
class PacKeyListenerTest {

    /**
     * The mappings used for the test.
     */
    private Map<Integer, Action> mappings;

    /**
     * Counter used to verify whether actions were executed.
     */
    private int counter;

    /**
     * Listener under test.
     */
    private PacKeyListener listener;

    /**
     * Sets up a fresh listener and mappings before each test.
     */
    @BeforeEach
    void setUp() {
        mappings = new HashMap<>();
        counter = 0;

        mappings.put(KeyEvent.VK_UP, () -> counter++);

        listener = new PacKeyListener(mappings);
    }

    /**
     * Verifies that a mapped key executes its action.
     */
    @Test
    void mappedKeyExecutesAction() {
        KeyEvent event = createKeyEvent(KeyEvent.VK_UP);

        listener.keyPressed(event);

        assertEquals(1, counter);
    }

    /**
     * Verifies that an unmapped key does not execute any action.
     */
    @Test
    void unmappedKeyDoesNothing() {
        KeyEvent event = createKeyEvent(KeyEvent.VK_DOWN);

        listener.keyPressed(event);

        assertEquals(0, counter);
    }

    /**
     * Helper method to create a KeyEvent for testing.
     */
    private KeyEvent createKeyEvent(int keyCode) {
        Component source = new JPanel();
        return new KeyEvent(
                source,
                KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(),
                0,
                keyCode,
                KeyEvent.CHAR_UNDEFINED
        );
    }
}