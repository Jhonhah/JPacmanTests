package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.PacmanConfigurationException;
import nl.tudelft.jpacman.board.Board;
import nl.tudelft.jpacman.board.BoardFactory;
import nl.tudelft.jpacman.board.Square;

import nl.tudelft.jpacman.npc.Ghost;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.*;
import java.util.List;
import java.util.stream.Stream;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;


import static org.junit.jupiter.api.Assertions.*;

class MapParserTest {
    private MapParser mapParser;
    private BoardFactory boardFactory;
    private LevelFactory levelFactory;

    // for parseMap(list<String> text)
    @ParameterizedTest
    @MethodSource("textMaps")
    void parseMapText(String description, List<String> text, int expectedGhosts,
                  int expectedGrounds, int expectedWalls
    ) {
        boardFactory = mock(BoardFactory.class);
        Square ground = mock(Square.class);
        Square wall = mock (Square.class);
        Board board = mock (Board.class);
        
        when(boardFactory.createGround()).thenReturn(ground);
        when(boardFactory.createWall()).thenReturn(wall);
        when(boardFactory.createBoard(any())).thenReturn(board);

        levelFactory = mock(LevelFactory.class);
        Pellet pellet = mock(Pellet.class);
        Ghost ghost = mock(Ghost.class);
        Level level = mock(Level.class);

        when(levelFactory.createPellet()).thenReturn(pellet);
        when(levelFactory.createGhost()).thenReturn(ghost);
        when(levelFactory.createLevel(any(), anyList(), anyList())).thenReturn(level);

        mapParser = new MapParser(levelFactory, boardFactory);
        assertEquals(level, mapParser.parseMap(text));
        verify(boardFactory, times(expectedWalls)).createWall();
        verify(boardFactory, times(expectedGrounds)).createGround();
        verify(levelFactory, times(expectedGhosts)).createGhost();
    }
    static Stream<Arguments> textMaps(){
        return Stream.of(
            Arguments.of("one wall", List.of("#"), 0, 0, 1),
            Arguments.of("one ground, wall, pellet, ghost", List.of(" #.G"), 1, 3, 1),
            Arguments.of("multiple walls, grounds, pellets, ghosts", List.of(
                 "  #.G",
                 "##   ",
                 " .G##",
                 "     "
            ), 2, 15, 5),
            Arguments.of("player ground pellet, ghost", List.of("P .G"), 1, 4, 0)
        );
    }

    // for invalid input
    @ParameterizedTest
    @MethodSource("invalidText")
    void invalidTextParseMap(String description, List<String> text){
        mapParser = new MapParser(mock(LevelFactory.class), 
        mock(BoardFactory.class));
        assertThrows(PacmanConfigurationException.class, () -> mapParser.parseMap(text));
    }
    static Stream<Arguments> invalidText() {
        return Stream.of(
            Arguments.of("null map", null),
            Arguments.of("Empty map", List.of()),
            Arguments.of("empty row", List.of("")),
            Arguments.of("different length rows", List.of("###", "##")),
            Arguments.of("invalid character", List.of("A"))
        );
    }

    // for parseMap(Inputstream Source)
    @ParameterizedTest
    @ValueSource(strings ={"##", "# #\nP..", "G."})
    void parseMapInputStream(String text) throws IOException {
        boardFactory = mock(BoardFactory.class);
        Square ground = mock(Square.class);
        Square wall = mock (Square.class);
        Board board = mock (Board.class);
        
        when(boardFactory.createGround()).thenReturn(ground);
        when(boardFactory.createWall()).thenReturn(wall);
        when(boardFactory.createBoard(any())).thenReturn(board);

        levelFactory = mock(LevelFactory.class);
        Pellet pellet = mock(Pellet.class);
        Ghost ghost = mock(Ghost.class);
        Level level = mock(Level.class);

        when(levelFactory.createPellet()).thenReturn(pellet);
        when(levelFactory.createGhost()).thenReturn(ghost);
        when(levelFactory.createLevel(any(), anyList(), anyList())).thenReturn(level);

        mapParser = new MapParser(levelFactory, boardFactory);
        InputStream in = new ByteArrayInputStream(text.getBytes());
        assertDoesNotThrow(() -> mapParser.parseMap(in));
    }

    // for ParseMap(String map)

    @Test
    void parseMapFilepath() {
        String path ="/simplemap.txt";

        boardFactory = mock(BoardFactory.class);
        Square ground = mock(Square.class);
        Square wall = mock (Square.class);
        Board board = mock (Board.class);
        
        when(boardFactory.createGround()).thenReturn(ground);
        when(boardFactory.createWall()).thenReturn(wall);
        when(boardFactory.createBoard(any())).thenReturn(board);

        levelFactory = mock(LevelFactory.class);
        Pellet pellet = mock(Pellet.class);
        Ghost ghost = mock(Ghost.class);
        Level level = mock(Level.class);

        when(levelFactory.createPellet()).thenReturn(pellet);
        when(levelFactory.createGhost()).thenReturn(ghost);
        when(levelFactory.createLevel(any(), anyList(), anyList())).thenReturn(level);
        
        mapParser = new MapParser(levelFactory, boardFactory);
        assertDoesNotThrow(() -> mapParser.parseMap(path));
    }
    // file name that doesn't exist
    @Test
    void parseMapInvalidFilepath() {
        String path ="/invalidmap.txt";
        mapParser = new MapParser(mock(LevelFactory.class), mock(BoardFactory.class));
        assertThrows(PacmanConfigurationException.class, () -> mapParser.parseMap(path));
    }

    @Test
    void getBoardCreator() {
        boardFactory = mock(BoardFactory.class);
        levelFactory = mock(LevelFactory.class);
        mapParser = new MapParser(levelFactory, boardFactory);
        assertEquals(boardFactory, mapParser.getBoardCreator());
    }
}