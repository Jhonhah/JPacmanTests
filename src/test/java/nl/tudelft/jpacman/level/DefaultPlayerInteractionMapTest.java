package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.npc.Ghost;
import nl.tudelft.jpacman.points.PointCalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

/**
 * Tests for DefaultPlayerInteractionMap.
 */
public class DefaultPlayerInteractionMapTest {

    private PointCalculator pointCalculator;
    private DefaultPlayerInteractionMap interactionMap;

    @BeforeEach
    void setUp() {
        pointCalculator = mock(PointCalculator.class);
        interactionMap = new DefaultPlayerInteractionMap(pointCalculator);
    }

    @Test
    void playerCollidesWithGhost() {
        Player player = mock(Player.class);
        Ghost ghost = mock(Ghost.class);

        interactionMap.collide(player, ghost);

        verify(pointCalculator).collidedWithAGhost(player, ghost);
        verify(player).setAlive(false);
        verify(player).setKiller(ghost);
    }

    @Test
    void playerCollidesWithPellet() {
        Player player = mock(Player.class);
        Pellet pellet = mock(Pellet.class);

        interactionMap.collide(player, pellet);

        verify(pointCalculator).consumedAPellet(player, pellet);
        verify(pellet).leaveSquare();
    }
}


