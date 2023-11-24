package Pong.model.elements;

import Pong.controller.CourtController;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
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
        paddle.setPosition(paddle.moveUp());
        paddle.setPosition(paddle.moveDown());
        assertEquals(20,paddle.getPosition().getY());
        paddle.setPosition(paddle.moveUp());
        paddle.setPosition(paddle.moveUp());
        assertEquals(14,paddle.getPosition().getY());
        paddle.setPosition(paddle.moveDown());
        paddle.setPosition(paddle.moveDown());
        paddle.setPosition(paddle.moveDown());
        assertEquals(23,paddle.getPosition().getY());
    }


}
