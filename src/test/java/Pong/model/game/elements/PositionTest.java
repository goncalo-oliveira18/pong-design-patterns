package Pong.model.game.elements;

import Pong.model.game.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class PositionTest {
    private Position position;
    @BeforeEach
    public void setUp(){
        position = new Position(5, 15);
    }

    @Test
    public void testGetPosition(){
        assertEquals(5,position.getX());
        assertEquals(15,position.getY());
    }

    @Test
    public void testSetPosition() {
        Position positionSpy = spy(position);
        positionSpy.setX(5);
        positionSpy.setX(5);
        positionSpy.setX(2);
        verify(positionSpy, times(2)).setX(5);
        verify(positionSpy, times(1)).setX(2);

        positionSpy.setY(10);
        positionSpy.setY(10);
        positionSpy.setY(20);
        verify(positionSpy, times(2)).setY(10);
        verify(positionSpy, times(1)).setY(20);


    }
}
