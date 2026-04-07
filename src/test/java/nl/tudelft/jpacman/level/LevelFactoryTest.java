package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.npc.Ghost;
import nl.tudelft.jpacman.npc.ghost.GhostFactory;
import nl.tudelft.jpacman.points.PointCalculator;
import nl.tudelft.jpacman.sprite.PacManSprites;
import nl.tudelft.jpacman.sprite.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelFactoryTest {

    private PacManSprites sprites;
    private GhostFactory ghostFactory;
    private PointCalculator pointCalculator;
    private LevelFactory factory;

    @BeforeEach
    void setup() {
        sprites = mock(PacManSprites.class);
        ghostFactory = mock(GhostFactory.class);
        pointCalculator = mock(PointCalculator.class);
        factory = new LevelFactory(sprites, ghostFactory, pointCalculator);
    }

    @Test
    void createLevelReturnsNonNullLevel() {
        Board board = mock(Board.class);
        Ghost ghost = mock(Ghost.class);
        Square start = mock(Square.class);

        Level level = factory.createLevel(board, List.of(ghost), List.of(start));

        assertNotNull(level);
        assertTrue(level instanceof Level);
    }

    @Test
    void createGhostCyclesThroughAllGhostTypes() {
        Ghost one = mock(Ghost.class);
        Ghost two = mock(Ghost.class);
        Ghost three = mock(Ghost.class);
        Ghost four = mock(Ghost.class);

        when(ghostFactory.createBlinky()).thenReturn(one);
        when(ghostFactory.createInky()).thenReturn(two);
        when(ghostFactory.createPinky()).thenReturn(three);
        when(ghostFactory.createClyde()).thenReturn(four);

        assertEquals(one, factory.createGhost());
        assertEquals(two, factory.createGhost());
        assertEquals(three, factory.createGhost());
        assertEquals(four, factory.createGhost());
    }


    @Test
    void createPelletUsesCorrectValueAndSprite() {
        Sprite pelletSprite = mock(Sprite.class);
        when(sprites.getPelletSprite()).thenReturn(pelletSprite);

        Pellet pellet = factory.createPellet();

        assertEquals(10, pellet.getValue());
        assertEquals(pelletSprite, pellet.getSprite());
    }
    @Test
    void randomGhostHasEmptyMove() throws Exception {
        Sprite dummy = mock(Sprite.class);

        Map<Direction, Sprite> ghostSprites = new EnumMap<>(Direction.class);
        ghostSprites.put(Direction.NORTH, dummy);
        ghostSprites.put(Direction.SOUTH, dummy);
        ghostSprites.put(Direction.EAST, dummy);
        ghostSprites.put(Direction.WEST, dummy);

        Ghost randomGhost = instantiateRandomGhost(ghostSprites);

        assertEquals(Optional.empty(), randomGhost.nextAiMove());
    }

    // Helper to instantiate private inner class
    private Ghost instantiateRandomGhost(Map<Direction, Sprite> sprites) throws Exception {
        Class<?> clazz = Class.forName("nl.tudelft.jpacman.level.LevelFactory$RandomGhost");
        Constructor<?> ctor = clazz.getDeclaredConstructor(Map.class);
        ctor.setAccessible(true);
        return (Ghost) ctor.newInstance(sprites);
    }
}


