import Pong.Position;
import Pong.elements.Ball;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
}
