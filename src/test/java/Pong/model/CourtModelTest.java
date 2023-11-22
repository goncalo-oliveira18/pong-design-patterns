import Pong.model.Position;
import Pong.model.CourtModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

public class CourtModelTest {
    private CourtModel courtModel;
    @BeforeEach
    public void setUp(){
        courtModel=new CourtModel();
    }
    @Test
    public void testCourtConstructor(){
        Position paddle1Position=courtModel.getPaddle1().getPosition();
        Position paddle2Position=courtModel.getPaddle2().getPosition();
        assertEquals(21,paddle1Position.getY());
        assertEquals(0,paddle1Position.getX());
        assertEquals(21,paddle2Position.getY());
        assertEquals(166,paddle2Position.getX());
    }

    /*
    @Test
    public void movePaddleTest(){

        Position position = new Position(10, 10);
        Court court1 = Mockito.mock(Court.class);
        Paddle paddle1 = Mockito.mock(Paddle.class);
        Paddle paddle2 = Mockito.mock(Paddle.class);
        Mockito.when(court1.getPaddle1()).thenReturn(paddle1);
        Mockito.when(court1.getPaddle2()).thenReturn(paddle2);
        Mockito.when(court1.canPaddleMove(position)).thenReturn(true);
        court1.movePaddle(position, 1);
        verify(paddle1, times(1)).setPosition(position);
    }

     */
}
