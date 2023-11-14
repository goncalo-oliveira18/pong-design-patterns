

import Pong.Position;
import Pong.elements.Paddle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PaddleTest {
    private Paddle paddle;
    @BeforeEach
    public void setUp(){
        paddle=new Paddle(new Position(10,20),4,8);
    }
    @Test
    public void testPaddleConstructor(){
        Position position = paddle.getPosition();
        assertNotNull(position);
        assertEquals(10, position.getX());
        assertEquals(20, position.getY());
    }

}
