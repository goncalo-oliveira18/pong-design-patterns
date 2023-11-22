package elements;

import Pong.model.Position;
import Pong.model.elements.BallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class BallModelTest {
    private BallModel ball;

    @BeforeEach
    public void setup(){
        ball = new BallModel(5, 10, 4);
    }

    @Test
    public void testBallConstructor(){
        Position position = ball.getPosition();
        assertNotNull(position);
        assertEquals(5, position.getX());
        assertEquals(10, position.getY());
    }

    @Test
    public void testSetDirection() {
        BallModel mock_ball = mock(BallModel.class);
        mock_ball.setXDirection(5);
        mock_ball.setXDirection(5);
        mock_ball.setXDirection(10);
        verify(mock_ball, times(2)).setXDirection(5);
        verify(mock_ball, times(1)).setXDirection(10);

        mock_ball.setYDirection(5);
        mock_ball.setYDirection(5);
        mock_ball.setYDirection(10);
        verify(mock_ball, times(2)).setYDirection(5);
        verify(mock_ball, times(1)).setYDirection(10);
    }

    @Test
    public void testGetDirection() {
        ball.setXDirection(5);
        ball.setYDirection(6);
      
        assertEquals(5,ball.getXDirection());
        assertEquals(6,ball.getYDirection());

        ball.setXDirection(7);
        ball.setYDirection(8);

        assertEquals(7,ball.getXDirection());
        assertEquals(8,ball.getYDirection());
    }

    @Test
    public void testMove() {
        ball.setXDirection(1);
        ball.setYDirection(-1);
        Position p1 = ball.move();
        Position expectedPosition1 = new Position(8, 7);
        assertEquals(expectedPosition1.getX(), p1.getX());
        assertEquals(expectedPosition1.getY(), p1.getY());


        ball.setXDirection(-1);
        ball.setYDirection(1);
        Position p2 = ball.move();
        Position expectedPosition2 = new Position(2, 13);
        assertEquals(expectedPosition2.getX(), p2.getX());
        assertEquals( expectedPosition2.getY(), p2.getY());

    }

    @Test
    public void testSetGetSpeed() {
        ball.setSpeed(5);
        assertEquals(5, ball.getSpeed());
        ball.setSpeed(7);
        assertEquals(7, ball.getSpeed());

    }
}
