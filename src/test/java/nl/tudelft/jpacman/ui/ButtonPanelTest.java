package nl.tudelft.jpacman.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link ButtonPanel}.
 *
 * These tests verify:
 * - one button is created for each supplied action;
 * - clicking a button executes its action.
 */
class ButtonPanelTest {

    /**
     * Button mappings used in the tests.
     */
    private Map<String, Action> buttons;

    /**
     * Counter used to verify button action execution.
     */
    private int counter;

    /**
     * Parent frame used by the panel.
     */
    private JFrame frame;

    /**
     * Creates fresh test data before each test.
     */
    @BeforeEach
    void setUp() {
        buttons = new LinkedHashMap<>();
        counter = 0;
        frame = new JFrame();
    }

    /**
     * Verifies that one button is created per supplied mapping.
     */
    @Test
    void createsOneButtonPerMapping() {
        buttons.put("Start", () -> counter++);
        buttons.put("Stop", () -> counter++);

        ButtonPanel panel = new ButtonPanel(buttons, frame);

        assertEquals(2, panel.getComponentCount());
    }

    /**
     * Verifies that clicking a button executes its associated action.
     */
    @Test
    void clickingButtonExecutesAction() {
        buttons.put("Start", () -> counter++);

        ButtonPanel panel = new ButtonPanel(buttons, frame);
        JButton button = (JButton) panel.getComponent(0);

        button.doClick();

        assertEquals(1, counter);
    }
}