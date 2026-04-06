package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.npc.Ghost;
import nl.tudelft.jpacman.points.PointCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PlayerCollisionsTest {

    private PointCalculator pointCalculator;
    private PlayerCollisions collisions;
    private Player player;
    private Ghost ghost;
    private Pellet pellet;

    @BeforeEach
    void setUp() {
        pointCalculator = mock(PointCalculator.class);
        collisions = new PlayerCollisions(pointCalculator);
        player = mock(Player.class);
        ghost = mock(Ghost.class);
        pellet = mock(Pellet.class);
    }

    @Test
    void playerCollidesWithGhost() {
        collisions.collide(player, ghost);
        verify(pointCalculator).collidedWithAGhost(player, ghost);
        verify(player).setAlive(false);
        verify(player).setKiller(ghost);
    }

    @Test
    void ghostCollidesWithPlayer() {
        collisions.collide(ghost, player);
        verify(pointCalculator).collidedWithAGhost(player, ghost);
        verify(player).setAlive(false);
        verify(player).setKiller(ghost);
    }

    @Test
    void playerCollidesWithPellet() {
        collisions.collide(player, pellet);
        verify(pointCalculator).consumedAPellet(player, pellet);
        verify(pellet).leaveSquare();
    }

    @Test
    void pelletCollidesWithPlayer() {
        collisions.collide(pellet, player);
        verify(pointCalculator).consumedAPellet(player, pellet);
        verify(pellet).leaveSquare();
    }

    @Test
    void ghostCollidesWithGhostDoesNothing() {
        collisions.collide(ghost, ghost);
        verifyNoInteractions(pointCalculator);
    }

    @Test
    void pelletCollidesWithGhostDoesNothing() {
        collisions.collide(pellet, ghost);
        verifyNoInteractions(pointCalculator);
    }
}


