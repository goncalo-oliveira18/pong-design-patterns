package Pong.model.elements;

import Pong.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;

public class PaddleModelTest {
    private PaddleModel paddle;
    @BeforeEach
    public void setUp(){
        paddle=new PaddleModel(10,20,4,8);
    }
    @Test
    public void testPaddleConstructor(){
        Position position = paddle.getPosition();
        assertNotNull(position);
        assertEquals(20, position.getY());
    }
    @Test
    public void testMoveUp_Down(){
        paddle.setPosition(paddle.moveUpOne());
        paddle.setPosition(paddle.moveDownOne());
        assertEquals(20,paddle.getPosition().getY());
        paddle.setPosition(paddle.moveUpOne());
        paddle.setPosition(paddle.moveUpOne());
        assertEquals(14,paddle.getPosition().getY());
        paddle.setPosition(paddle.moveDownOne());
        paddle.setPosition(paddle.moveDownOne());
        paddle.setPosition(paddle.moveDownOne());
        assertEquals(23,paddle.getPosition().getY());
    }


}
