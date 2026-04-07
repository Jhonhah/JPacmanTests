package nl.tudelft.jpacman.level;

import nl.tudelft.jpacman.board.BasicUnit;
import nl.tudelft.jpacman.board.Unit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

class CollisionInteractionMapTest {
    private CollisionInteractionMap cMap;
    static class C1 extends BasicUnit {}
    static class C2 extends BasicUnit {}
    static class C3 extends  C1 {};

    @BeforeEach
    void setUp() {
        cMap = new CollisionInteractionMap();
    }

    @Test
    void AsymmetricCollisionTest() {
        C1 c1 = new C1();
        C2 c2 = new C2();
        CollisionInteractionMap.CollisionHandler<C1,C2> handler = mock(CollisionInteractionMap.CollisionHandler.class);
        cMap.onCollision(C1.class, C2.class, false, handler);
        cMap.collide(c1, c2);
        verify(handler, times(1)).handleCollision(c1, c2);
    }

    @Test
    void AsymmetricCollisionTestReverse() {
        C1 c1 = new C1();
        C2 c2 = new C2();
        CollisionInteractionMap.CollisionHandler<C1,C2> handler = mock(CollisionInteractionMap.CollisionHandler.class);
        cMap.onCollision(C1.class, C2.class, false, handler);
        cMap.collide(c2, c1);
        verify(handler, times(0)).handleCollision(any(), any());
    }

    @Test
    void SymmetricCollisionTestReverse() {
        C1 c1 = new C1();
        C2 c2 = new C2();
        CollisionInteractionMap.CollisionHandler<C1,C2> handler = mock(CollisionInteractionMap.CollisionHandler.class);
        cMap.onCollision(C1.class, C2.class, true, handler);
        cMap.collide(c2, c1);
        verify(handler, times(1)).handleCollision(c1, c2);
    }

    @Test
    void subClassCollisionTest() {
        C2 c2 = new C2();
        C3 c3 = new C3();
        CollisionInteractionMap.CollisionHandler<BasicUnit, BasicUnit> handler = mock(CollisionInteractionMap.CollisionHandler.class);
        cMap.onCollision(BasicUnit.class, BasicUnit.class, false, handler);
        cMap.collide(c3, c2);
        verify(handler, times(1)).handleCollision(c3, c2);
    }
    
    @Test
    void NoCollisionHandlerTest(){
        C1 c1 = new C1();
        C2 c2 = new C2();
        assertDoesNotThrow(() -> cMap.collide(c1, c2));
    }

    @Test
    void SuperClassChosenIfNoSubclassCollisionTest(){
        C3 c3 = new C3();
        C2 c2 = new C2();
        CollisionInteractionMap.CollisionHandler<C1,C2> handler = mock(CollisionInteractionMap.CollisionHandler.class);
        cMap.onCollision(C1.class, C2.class, false, handler);
        cMap.collide(c3, c2);
        verify(handler, times(1)).handleCollision(c3, c2);
    }

    @Test
    void NewHandlerOverridesOldHandler() {
        C1 c1 = new C1();
        C2 c2 = new C2();

        var first = mock(CollisionInteractionMap.CollisionHandler.class);
        var second = mock(CollisionInteractionMap.CollisionHandler.class);

        cMap.onCollision(C1.class, C2.class, false, first);
        cMap.onCollision(C1.class, C2.class, false, second);

        cMap.collide(c1, c2);

        verify(first, never()).handleCollision(any(), any());
        verify(second, times(1)).handleCollision(c1, c2);
    }
    @Test
    void OneWayOnCollisionOverloadCreatesSymmetricHandlers() {
        C1 c1 = new C1();
        C2 c2 = new C2();

        CollisionInteractionMap.CollisionHandler<C1, C2> handler =
                mock(CollisionInteractionMap.CollisionHandler.class);

        cMap.onCollision(C1.class, C2.class, (CollisionInteractionMap.CollisionHandler<C1, C2>) handler);

        cMap.collide(c1, c2);
        cMap.collide(c2, c1);

        verify(handler, times(2)).handleCollision(c1, c2);
    }
}