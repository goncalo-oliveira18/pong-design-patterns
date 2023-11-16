import Pong.Court;
import Pong.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

}
