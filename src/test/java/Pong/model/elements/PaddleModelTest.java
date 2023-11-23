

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
    public void testMovePaddle(){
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
    @Test
    public void movePaddleTest(){

        Position position = new Position(10, 10);
        CourtModel court1 = Mockito.mock(CourtModel.class);
        PaddleModel paddle1 = Mockito.mock(PaddleModel.class);
        PaddleModel paddle2 = Mockito.mock(PaddleModel.class);
        Mockito.when(court1.getPaddle1()).thenReturn(paddle1);
        Mockito.when(court1.getPaddle2()).thenReturn(paddle2);
        Mockito.when(court1.canPaddleMove(position)).thenReturn(true);
        court1.movePaddle(position, 1);
        verify(paddle1, times(1)).setPosition(position);
    }

}
