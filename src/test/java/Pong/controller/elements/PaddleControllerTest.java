import Pong.controller.elements.PaddleController1;
import Pong.controller.elements.PaddleController2;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class PaddleControllerTest {
    private PaddleController1 paddleController1;
    private PaddleController2 paddleController2;
    @BeforeEach
    public void setUp(){
        CourtModel model = Mockito.mock(CourtModel.class);
        paddleController1=new PaddleController1(model);
        paddleController2=new PaddleController2(model);
    }
    @Test
    public void canPaddleMoveTest() {
        Position position1 = new Position(0, -1);
        Position position2 = new Position(0, -100);
        Position position3 = new Position(30, 0);
        Position position4 = new Position(10, 25);
        Position position5 = new Position(20, 42);
        Position position6 = new Position(20, 80);
        assertFalse(paddleController1.canPaddleMove(position1));
        assertFalse(paddleController1.canPaddleMove(position2));
        assertTrue(paddleController1.canPaddleMove(position3));
        assertTrue(paddleController1.canPaddleMove(position4));
        assertTrue(paddleController1.canPaddleMove(position5));
        assertFalse(paddleController1.canPaddleMove(position6));
    }
    @Test
    public void movePaddleTest(){
        Mockito.when()

    }
}

/*
Position position = new Position(10, 10);
        CourtModel court1 = Mockito.mock(CourtModel.class);
        PaddleModel paddle1 = Mockito.mock(PaddleModel.class);
        PaddleModel paddle2 = Mockito.mock(PaddleModel.class);
        Mockito.when(court1.getPaddle1()).thenReturn(paddle1);
        Mockito.when(court1.getPaddle2()).thenReturn(paddle2);
        Mockito.when(court1.canPaddleMove(position)).thenReturn(true);
        court1.movePaddle(position, 1);
        verify(paddle1, times(1)).setPosition(position);
 */
