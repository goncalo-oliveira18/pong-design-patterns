import Pong.Court;
import Pong.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CourtTest {
    private Court court;
    @BeforeEach
    public void setUp(){
        court=new Court(170,50);
    }
    @Test
    public void testCourtConstructor(){
        Position paddle1Position=court.getPaddle1().getPosition();
        Position paddle2Position=court.getPaddle2().getPosition();
        assertEquals(21,paddle1Position.getY());
        assertEquals(0,paddle1Position.getX());
        assertEquals(21,paddle2Position.getY());
        assertEquals(166,paddle2Position.getX());
    }
@Test
    public void canPaddleMoveTest(){
        Position position1=new Position(0,-1);
        Position position2=new Position(0,-100);
        Position position3=new Position(30,0);
        Position position4=new Position(10,25);
        Position position5=new Position(20,42);
        Position position6=new Position(20,80);
        assertFalse(court.canPaddleMove(position1));
        assertFalse(court.canPaddleMove(position2));
        assertTrue(court.canPaddleMove(position3));
        assertTrue(court.canPaddleMove(position4));
        assertTrue(court.canPaddleMove(position5));
        assertFalse(court.canPaddleMove(position6));







}
}
