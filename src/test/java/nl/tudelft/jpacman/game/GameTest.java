package nl.tudelft.jpacman.game;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.level.Level;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.points.PointCalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameTest {

    private PointCalculator mockPointCalculator;

    private TestGame game;

    @BeforeEach
    void setUp() {
        mockPointCalculator = mock(PointCalculator.class);
        game = new TestGame(mockPointCalculator);
    }

    @Test
    void testGameInitial() {
        assertFalse(game.isInProgress());
    }

    @Test
    void testStartGameValid() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();

        assertTrue(game.isInProgress());
        verify(game.getLevel()).addObserver(game);
        verify(game.getLevel()).start();
    }

    @Test
    void testStartGameNoAlivePlayers() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(false);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();

        assertFalse(game.isInProgress());
        verify(game.getLevel(), never()).start();
    }

    @Test
    void testStartGameNoPellets() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(0);

        game.start();

        assertFalse(game.isInProgress());
        verify(game.getLevel(), never()).start();
    }

    @Test
    void testStartGameAlreadyInProgress() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();
        assertTrue(game.isInProgress());

        game.start();

        assertTrue(game.isInProgress());
        verify(game.getLevel(), times(1)).start();
    }

    @Test
    void testStopGame() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();
        assertTrue(game.isInProgress());

        game.stop();

        assertFalse(game.isInProgress());
        verify(game.getLevel()).stop();
    }

    @Test
    void testStopGameNotInProgress() {
        game.stop();

        assertFalse(game.isInProgress());
        verify(game.getLevel(), never()).stop();
    }

    @Test
    void testMove() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();
        game.move(game.getPlayers().getFirst(), Direction.NORTH);

        verify(game.getLevel()).move(game.getPlayers().getFirst(), Direction.NORTH);
        verify(mockPointCalculator).pacmanMoved(game.getPlayers().getFirst(), Direction.NORTH);
    }

    @Test
    void testMoveNoGame() {
        game.move(game.getPlayers().getFirst(), Direction.NORTH);

        verify(game.getLevel(), never()).move(any(), any());
        verify(mockPointCalculator, never()).pacmanMoved(any(), any());
    }

    @Test
    void testLevelWonStopsGame() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();
        assertTrue(game.isInProgress());

        game.levelWon();

        assertFalse(game.isInProgress());
        verify(game.getLevel()).stop();
    }

    @Test
    void testLevelLostStopsGame() {
        when(game.getLevel().isAnyPlayerAlive()).thenReturn(true);
        when(game.getLevel().remainingPellets()).thenReturn(10);

        game.start();
        assertTrue(game.isInProgress());

        game.levelLost();

        assertFalse(game.isInProgress());
        verify(game.getLevel()).stop();
    }

    private static class TestGame extends Game {

        private final Level level;
        private final List<Player> players;

        public TestGame(PointCalculator pointCalculator) {
            super(pointCalculator);
            this.level = mock(Level.class);
            this.players = List.of(mock(Player.class));
        }

        @Override
        public List<Player> getPlayers() {
            return players;
        }

        @Override
        public Level getLevel() {
            return level;
        }
    }
}