package nl.tudelft.jpacman.level;

import net.jqwik.api.*;
import net.jqwik.api.arbitraries.*;
import net.jqwik.api.constraints.*;

import nl.tudelft.jpacman.board.Direction;
import nl.tudelft.jpacman.board.Unit;
import nl.tudelft.jpacman.sprite.AnimatedSprite;
import nl.tudelft.jpacman.sprite.Sprite;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Map;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

class PlayerTest {
    private Player newPlayer() {
        return new Player(mockSpriteMap(), mock(AnimatedSprite.class));
    }

    private Map<Direction, Sprite> mockSpriteMap() {
        Map<Direction, Sprite> map = new java.util.EnumMap<>(Direction.class);
        for (Direction d : Direction.values()) {
            map.put(d, mock(Sprite.class));
        }
        return map;
    }
    @Property
    void addingPointsAccumulatesCorrectly(@ForAll @IntRange(min = 0, max = 5000) int p1,
                                              @ForAll @IntRange(min = 0, max = 5000) int p2) {

        Player player = newPlayer();

        player.addPoints(p1);
        player.addPoints(p2);

        assertThat(player.getScore()).isEqualTo(p1 + p2);
    }

    @Property
    void aliveStateTransitionsBehaveCorrectly(@ForAll boolean newState) {
        Player player = newPlayer();

        player.setAlive(newState);

        assertThat(player.isAlive()).isEqualTo(newState);
    }

    @Property
    void killerIsClearedWhenPlayerRevives(@ForAll("units") Unit killer) {
        Player player = newPlayer();

        player.setKiller(killer);
        player.setAlive(false);
        player.setAlive(true);

        assertThat(player.getKiller()).isNull();
    }

    @Provide
    Arbitrary<Unit> units() {
        return Arbitraries.of(mock(Unit.class), mock(Unit.class));
    }

    @Property
    void alivePlayerReturnsDirectionalSprite(@ForAll Direction direction) {
        var spriteMap = mockSpriteMap();
        var death = mock(AnimatedSprite.class);

        Player player = new Player(spriteMap, death);
        player.setDirection(direction);

        Assertions.assertThat(player.getSprite()).isEqualTo(spriteMap.get(direction));
    }

    @Property
    void deadPlayerReturnsDeathSprite() {
        var spriteMap = mockSpriteMap();
        var death = mock(AnimatedSprite.class);

        Player player = new Player(spriteMap, death);
        player.setAlive(false);

        Assertions.assertThat(player.getSprite()).isSameAs(death);
    }

}