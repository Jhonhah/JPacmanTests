package nl.tudelft.jpacman.game;

import nl.tudelft.jpacman.level.Level;
import nl.tudelft.jpacman.level.Player;
import nl.tudelft.jpacman.level.PlayerFactory;
import nl.tudelft.jpacman.points.PointCalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameFactoryTest {

    private PlayerFactory mockPlayerFactory;

    private Player mockPlayer;

    private Level mockLevel;

    private PointCalculator mockPointCalculator;

    private GameFactory gameFactory;

    @BeforeEach
    void setUp() {
        mockPlayerFactory = mock(PlayerFactory.class);
        mockPlayer = mock(Player.class);
        mockLevel = mock(Level.class);
        mockPointCalculator = mock(PointCalculator.class);
        when(mockPlayerFactory.createPacMan()).thenReturn(mockPlayer);
        gameFactory = new GameFactory(mockPlayerFactory);
    }

    @Test
    void testValidPlayerFactory() {
        assertDoesNotThrow(() -> new GameFactory(mockPlayerFactory));
    }

    @Test
    void testNullPlayerFactory() {
        assertDoesNotThrow(() -> new GameFactory(null));
    }

    @Test
    void testCreateGame() {
        Game game = gameFactory.createSinglePlayerGame(mockLevel, mockPointCalculator);

        assertNotNull(game);
        assertThat(game).isInstanceOf(SinglePlayerGame.class);
        verify(mockPlayerFactory).createPacMan();
        assertNotNull(game.getPlayers());
        assertEquals(1, game.getPlayers().size());
        assertEquals(mockPlayer, game.getPlayers().getFirst());
    }

    @Test
    void testCreateGameMultiple() {
        Game game1 = gameFactory.createSinglePlayerGame(mockLevel, mockPointCalculator);
        Game game2 = gameFactory.createSinglePlayerGame(mockLevel, mockPointCalculator);

        assertNotNull(game1);
        assertNotNull(game2);
        assertNotEquals(game1, game2);
        assertNotNull(game1.getLevel());
        assertEquals(mockLevel, game1.getLevel());
        assertNotNull(game2.getLevel());
        assertEquals(mockLevel, game2.getLevel());
        verify(mockPlayerFactory, times(2)).createPacMan();
        assertNotNull(game1.getPlayers());
        assertEquals(1, game1.getPlayers().size());
        assertEquals(mockPlayer, game1.getPlayers().getFirst());
        assertNotNull(game2.getPlayers());
        assertEquals(1, game2.getPlayers().size());
        assertEquals(mockPlayer, game2.getPlayers().getFirst());
    }

    @Test
    void testCreateNullPointCalculator() {
        assertDoesNotThrow(() -> gameFactory.createSinglePlayerGame(mockLevel, null));
    }

    @Test
    void testCreateGameNullLevel() {
        assertThrows(AssertionError.class, () -> gameFactory.createSinglePlayerGame(null, mockPointCalculator));
    }

    @Test
    void testCreateBothNull() {
        assertThrows(AssertionError.class, () -> gameFactory.createSinglePlayerGame(null, null));
    }
}