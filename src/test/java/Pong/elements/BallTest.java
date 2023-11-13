import Pong.Position;
import Pong.elements.Ball;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class BallTest {
    private Ball ball;

    @BeforeEach
    public void setup(){
        ball = new Ball(5, 10, 4, 4);
    }

    @Test
    public void testBallConstructor(){
        Position position = ball.getPosition();
        assertNotNull(position);
        assertEquals(5, position.getX());
        assertEquals(10, position.getY());
    }

    @Test
    public void testSetPosition() {
        Ball mock_ball = mock(Ball.class);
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
    public void testMove() {
        ball.setXDirection(1);
        ball.setYDirection(-1);
        ball.move();
        assertEquals(8, ball.getPosition().getX());
        assertEquals(7, ball.getPosition().getY());

        ball.setXDirection(-1);
        ball.setYDirection(1);
        ball.move();
        assertEquals(5, ball.getPosition().getX());
        assertEquals(10, ball.getPosition().getY());

    }
}
