package Pong.model.game.elements;

import Pong.model.game.elements.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class PositionTest {
    Position position;

    @Test
    public void testGetPosition(){
        position = new Position(5, 15);
        assertEquals(5,position.getX());
        assertEquals(15,position.getY());
    }

    @Test
    public void testSetPosition() {
        position = mock(Position.class);
        position.setX(5);
        position.setX(5);
        position.setX(2);
        verify(position, times(2)).setX(5);
        verify(position, times(1)).setX(2);

        position.setY(10);
        position.setY(10);
        position.setY(20);
        verify(position, times(2)).setY(10);
        verify(position, times(1)).setY(20);


    }
}
