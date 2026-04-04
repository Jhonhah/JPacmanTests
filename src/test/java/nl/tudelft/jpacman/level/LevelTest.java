package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.board.Square;
import nl.tudelft.jpacman.board.Unit;
import nl.tudelft.jpacman.npc.Ghost;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelTest {

    private Board board;
    private CollisionMap collisions;

    @BeforeEach
    void setup() {
        board = mock(Board.class);
        collisions = mock(CollisionMap.class);
    }

    private Square mockSquare() {
        Square s = mock(Square.class);
        when(s.isAccessibleTo(any())).thenReturn(true);
        when(s.getOccupants()).thenReturn(List.of());
        when(s.getSquareAt(any())).thenReturn(s);
        return s;
    }

    @Test
    void registerPlayerAssignsStartSquare() {
        Square start = mockSquare();
        Player player = mock(Player.class);

        Level level = new Level(board, List.of(), List.of(start), collisions);
        level.registerPlayer(player);

        verify(player).occupy(start);
    }

    @Test
    void startSquareRotatesAcrossPlayers() {
        Square s1 = mockSquare();
        Square s2 = mockSquare();

        Player p1 = mock(Player.class);
        Player p2 = mock(Player.class);
        Player p3 = mock(Player.class);

        Level level = new Level(board, List.of(), List.of(s1, s2), collisions);

        level.registerPlayer(p1);
        level.registerPlayer(p2);
        level.registerPlayer(p3);

        verify(p1).occupy(s1);
        verify(p2).occupy(s2);
        verify(p3).occupy(s1);
    }

    @Test
    void levelStartsAndStops() {
        Level level = new Level(board, List.of(), List.of(mockSquare()), collisions);

        assertFalse(level.isInProgress());

        level.start();
        assertTrue(level.isInProgress());

        level.stop();
        assertFalse(level.isInProgress());
    }

    @Test
    void moveDoesNothingWhenNotInProgress() {
        Unit unit = mock(Unit.class);
        Square square = mockSquare();

        when(unit.hasSquare()).thenReturn(true);
        when(unit.getSquare()).thenReturn(square);

        Level level = new Level(board, List.of(), List.of(square), collisions);
        level.move(unit, Direction.EAST);

        verify(unit, never()).setDirection(any());
    }

    @Test
    void moveTriggersCollision() {
        Square from = mockSquare();
        Square to = mockSquare();

        Unit mover = mock(Unit.class);
        Unit occupant = mock(Unit.class);

        when(mover.hasSquare()).thenReturn(true);
        when(mover.getSquare()).thenReturn(from);
        when(from.getSquareAt(Direction.EAST)).thenReturn(to);
        when(to.getOccupants()).thenReturn(List.of(occupant));
        when(to.isAccessibleTo(mover)).thenReturn(true);

        Level level = new Level(board, List.of(), List.of(from), collisions);
        level.start();
        level.move(mover, Direction.EAST);

        verify(collisions).collide(mover, occupant);
    }

    @Test
    void observerNotifiedWhenLevelLost() {
        Player dead = mock(Player.class);
        when(dead.isAlive()).thenReturn(false);

        Level.LevelObserver observer = mock(Level.LevelObserver.class);

        Level level = new Level(board, List.of(), List.of(mockSquare()), collisions);
        level.addObserver(observer);
        level.registerPlayer(dead);

        level.start();

        verify(observer).levelLost();
    }

    @Test
    void removedObserverIsNotNotified() {
        Player dead = mock(Player.class);
        when(dead.isAlive()).thenReturn(false);

        Level.LevelObserver observer = mock(Level.LevelObserver.class);

        Level level = new Level(board, List.of(), List.of(mockSquare()), collisions);
        level.addObserver(observer);
        level.removeObserver(observer);
        level.registerPlayer(dead);

        level.start();

        verify(observer, never()).levelLost();
    }

    @Test
    void remainingPelletsCountsCorrectly() {
        Pellet pellet = mock(Pellet.class);
        Square pelletSquare = mock(Square.class);

        when(pelletSquare.getOccupants()).thenReturn(List.of(pellet));
        when(board.getWidth()).thenReturn(1);
        when(board.getHeight()).thenReturn(1);
        when(board.squareAt(0, 0)).thenReturn(pelletSquare);

        Level level = new Level(board, List.of(), List.of(pelletSquare), collisions);

        assertEquals(1, level.remainingPellets());
    }


    @Test
    void npcSchedulingStartsOnLevelStart() {
        Ghost ghost = mock(Ghost.class);
        when(ghost.getInterval()).thenReturn(100L);

        Level level = new Level(board, List.of(ghost), List.of(mockSquare()), collisions);
        level.start();

        verify(ghost).getInterval();
    }

    @Test
    void npcSchedulingStopsOnLevelStop() {
        Ghost ghost = mock(Ghost.class);
        when(ghost.getInterval()).thenReturn(100L);

        Level level = new Level(board, List.of(ghost), List.of(mockSquare()), collisions);
        level.start();
        level.stop();

        verify(ghost, atLeastOnce()).getInterval();
    }

    @Test
    void isAnyPlayerAliveReturnsTrueIfOneAlive() {
        Player alive = mock(Player.class);
        Player dead = mock(Player.class);
        when(alive.isAlive()).thenReturn(true);
        when(dead.isAlive()).thenReturn(false);

        Level level = new Level(board, List.of(), List.of(mockSquare()), collisions);
        level.registerPlayer(alive);
        level.registerPlayer(dead);

        assertTrue(level.isAnyPlayerAlive());
    }
}


