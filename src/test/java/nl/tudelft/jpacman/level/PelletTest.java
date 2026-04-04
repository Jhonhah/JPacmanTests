package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.sprite.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for the Pellet class.
 */
public class PelletTest {

    private Sprite sprite;
    private Pellet pellet;

    @BeforeEach
    void setUp() {
        sprite = mock(Sprite.class);
        pellet = new Pellet(10, sprite);
    }

    @Test
    void testGetValue() {
        assertEquals(10, pellet.getValue(),
                "Pellet should return the correct point value");
    }

    @Test
    void testGetSprite() {
        assertEquals(sprite, pellet.getSprite(),
                "Pellet should return the sprite passed in the constructor");
    }

    @Test
    void testConstructorStoresFields() {
        Pellet p = new Pellet(50, sprite);
        assertEquals(50, p.getValue());
        assertEquals(sprite, p.getSprite());
    }
}




