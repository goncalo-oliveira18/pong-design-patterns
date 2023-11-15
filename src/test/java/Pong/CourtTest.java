import Pong.Court;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CourtTest {
    private Court court;
    @BeforeEach
    public void setUp(){
        court=new Court(170,50);
    }
    @Test
    public void testCourtConstructor(){
    }
}
