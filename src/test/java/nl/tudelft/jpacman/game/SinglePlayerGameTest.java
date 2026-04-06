package nl.tudelft.jpacman.game;

import nl.tudelft.jpacman.level.Level;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.points.PointCalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SinglePlayerGameTest {

    private Player mockPlayer;

    private Level mockLevel;

    private PointCalculator mockPointCalculator;

    private SinglePlayerGame singlePlayerGame;

    @BeforeEach
    void setUp() {
        mockPlayer = mock(Player.class);
        mockLevel = mock(Level.class);
        mockPointCalculator = mock(PointCalculator.class);
        singlePlayerGame = new SinglePlayerGame(mockPlayer, mockLevel, mockPointCalculator);
    }

    @Test
    void testValid() {
        assertDoesNotThrow(() -> new SinglePlayerGame(mockPlayer, mockLevel, mockPointCalculator));
    }

    @Test
    void testNullPlayer() {
        assertThrows(AssertionError.class, () -> new SinglePlayerGame(null, mockLevel, mockPointCalculator));
    }

    @Test
    void testNullLevel() {
        assertThrows(AssertionError.class, () -> new SinglePlayerGame(mockPlayer, null, mockPointCalculator));
    }

    @Test
    void testNullPointCalculator() {
        assertDoesNotThrow(() -> new SinglePlayerGame(mockPlayer, mockLevel, null));
    }

    @Test
    void testAllNull() {
        assertThrows(AssertionError.class, () -> new SinglePlayerGame(null, null, null));
    }

    @Test
    void testRegisterPlayer() {
        verify(mockLevel).registerPlayer(mockPlayer);
    }

    @Test
    void testGetPlayers() {
        var players = singlePlayerGame.getPlayers();

        assertNotNull(players);
        assertEquals(1, players.size());
        assertEquals(mockPlayer, players.getFirst());
    }

    @Test
    void testGetLevel() {
        Level level = singlePlayerGame.getLevel();

        assertNotNull(level);
        assertEquals(mockLevel, level);
    }

    @Test
    void testGetPlayersSamePlayer() {
        var players1 = singlePlayerGame.getPlayers();
        var players2 = singlePlayerGame.getPlayers();

        assertNotNull(players1);
        assertNotNull(players2);
        assertEquals(players1.getFirst(), players2.getFirst());
    }

    @Test
    void testDifferentPlayers() {
        Player mockPlayer2 = mock(Player.class);
        SinglePlayerGame spg2 = new SinglePlayerGame(mockPlayer2, mockLevel, mockPointCalculator);

        assertEquals(mockPlayer, singlePlayerGame.getPlayers().getFirst());
        assertEquals(mockPlayer2, spg2.getPlayers().getFirst());
        assertNotEquals(singlePlayerGame.getPlayers().getFirst(), spg2.getPlayers().getFirst());
    }

    @Test
    void testDifferentLevels() {
        Level mockLevel2 = mock(Level.class);
        SinglePlayerGame spg2 = new SinglePlayerGame(mockPlayer, mockLevel2, mockPointCalculator);

        assertEquals(mockLevel, singlePlayerGame.getLevel());
        assertEquals(mockLevel2, spg2.getLevel());
        assertNotEquals(singlePlayerGame.getLevel(), spg2.getLevel());
    }

    @Test
    void testInstanceOfGame() {
        assertThat(singlePlayerGame).isInstanceOf(Game.class);
    }
}