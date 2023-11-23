import Pong.controller.elements.PaddleController1;
import Pong.model.CourtModel;
import Pong.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaddleControllerTest {
    private PaddleController1 paddleController;
    @BeforeEach
    public void setUp(){
        CourtModel model = Mockito.mock(CourtModel.class);
        paddleController=new PaddleController1(model);
    }
    @Test
    public void canPaddleMoveTest() {
        Position position1 = new Position(0, -1);
        Position position2 = new Position(0, -100);
        Position position3 = new Position(30, 0);
        Position position4 = new Position(10, 25);
        Position position5 = new Position(20, 42);
        Position position6 = new Position(20, 80);
        assertFalse(paddleController.canPaddleMove(position1));
        assertFalse(paddleController.canPaddleMove(position2));
        assertTrue(paddleController.canPaddleMove(position3));
        assertTrue(paddleController.canPaddleMove(position4));
        assertTrue(paddleController.canPaddleMove(position5));
        assertFalse(paddleController.canPaddleMove(position6));
    }
}
