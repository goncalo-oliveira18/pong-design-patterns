package Pong.model.game.elements;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SpikeModelTest {
    private SpikeModel spike;

    @BeforeEach
    public void setup(){
        spike = new SpikeModel(6, 7, 2, 3);
    }

    @Test
    public void testBallConstructor(){
        Position position = spike.getPosition();
        assertNotNull(position);
        assertEquals(6, position.getX());
        assertEquals(7, position.getY());
        int y_direction = spike.getYDirection();
        assertTrue(y_direction == 1 || y_direction == -1);
    }

    @Test
    public void testSetDirection() {
        SpikeModel spikeSpy = spy(spike);
        spikeSpy.setYDirection(2);
        assertEquals(2, spikeSpy.y_direction);
        spikeSpy.setYDirection(3);
        assertEquals(3, spikeSpy.y_direction);
        spikeSpy.setYDirection(2);
        assertEquals(2, spikeSpy.y_direction);
        verify(spikeSpy, times(2)).setYDirection(2);
        verify(spikeSpy, times(1)).setYDirection(3);
    }

    @Test
    public void testGetDirection() {
        spike.setYDirection(6);
        assertEquals(6, spike.getYDirection());
        spike.setYDirection(8);
        assertEquals(8, spike.getYDirection());
    }

    @Test
    public void testMove() {
        spike.y_direction = -1;
        Position p1 = spike.move();
        Position expectedPosition1 = new Position(6, 6);
        assertEquals(expectedPosition1.getX(), p1.getX());
        assertEquals(expectedPosition1.getY(), p1.getY());


        spike.y_direction = 1;
        Position p2 = spike.move();
        Position expectedPosition2 = new Position(6, 8);
        assertEquals(expectedPosition2.getX(), p2.getX());
        assertEquals(expectedPosition2.getY(), p2.getY());

    }

    @Test
    public void testSetGetSpeed() {
        spike.setSpeed(2);
        assertEquals(2, spike.getSpeed());
        spike.setSpeed(3);
        assertEquals(3, spike.getSpeed());

    }

    @Test
    public void getHeightTest(){
        assertEquals(spike.height, spike.getHeight());
    }

    @Test
    public void setHeightTest(){
        spike.setHeight(15);
        assertEquals(15, spike.height);
        spike.setHeight(9);
        assertEquals(9, spike.height);
    }

    @Test
    public void setWidthTest(){
        spike.setWidth(4);
        assertEquals(4, spike.width);
        spike.setWidth(36);
        assertEquals(36, spike.width);
    }
}
