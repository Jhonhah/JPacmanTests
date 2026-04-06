package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.PacManSprites;
import nl.tudelft.jpacman.sprite.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class PlayerFactoryTest {

    private PacManSprites sprites;
    private PlayerFactory factory;

    private Sprite up;
    private Sprite down;
    private Sprite left;
    private Sprite right;
    private AnimatedSprite death;

    @BeforeEach
    void setUp() {
        sprites = mock(PacManSprites.class);
        up = mock(Sprite.class);
        down = mock(Sprite.class);
        left = mock(Sprite.class);
        right = mock(Sprite.class);

        Map<Direction, Sprite> spriteMap = new EnumMap<>(Direction.class);
        spriteMap.put(Direction.NORTH, up);
        spriteMap.put(Direction.SOUTH, down);
        spriteMap.put(Direction.WEST, left);
        spriteMap.put(Direction.EAST, right);

        when(sprites.getPacmanSprites()).thenReturn(spriteMap);
        
        death = mock(AnimatedSprite.class);
        when(sprites.getPacManDeathAnimation()).thenReturn(death);

        factory = new PlayerFactory(sprites);
    }

    @Test
    void getSpritesReturnsSameInstance() {
        assertThat(factory.getSprites()).isSameAs(sprites);
    }

    @Test
    void createPacManCreatesNewPlayerEachTime() {
        Player p1 = factory.createPacMan();
        Player p2 = factory.createPacMan();

        assertThat(p1).isNotSameAs(p2);
    }

    @Test
    void createdPlayerStartsAliveWithScoreZero() {
        Player p = factory.createPacMan();

        assertThat(p.isAlive()).isTrue();
        assertThat(p.getScore()).isZero();
    }

    @Test
    void createdPlayerUsesDirectionalSprites() {
        Player p = factory.createPacMan();

        p.setDirection(Direction.NORTH);
        assertThat(p.getSprite()).isEqualTo(up);

        p.setDirection(Direction.SOUTH);
        assertThat(p.getSprite()).isEqualTo(down);

        p.setDirection(Direction.WEST);
        assertThat(p.getSprite()).isEqualTo(left);

        p.setDirection(Direction.EAST);
        assertThat(p.getSprite()).isEqualTo(right);
    }

    @Test
    void createdPlayerUsesDeathSpriteWhenDead() {
        Player p = factory.createPacMan();

        p.setAlive(false);

        assertThat(p.getSprite()).isEqualTo(death);
        verify(death).restart();
    }
}


