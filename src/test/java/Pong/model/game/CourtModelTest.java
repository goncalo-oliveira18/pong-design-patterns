package Pong.model.game;

import Pong.model.game.CourtModel;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.verify;

public class CourtModelTest {
    private CourtModel courtModel;
    @BeforeEach
    public void setUp(){
        courtModel=new CourtModel();
    }

    /*
    @Test
    public void testCourtConstructor(){
        Position paddle1Position=courtModel.getPaddle1().getPosition();
        Position paddle2Position=courtModel.getPaddle2().getPosition();
        assertEquals(21,paddle1Position.getY());
        assertEquals(0,paddle1Position.getX());
        assertEquals(21,paddle2Position.getY());
        assertEquals(166,paddle2Position.getX());
    }

*/



}
