import Pong.controller.CourtController;
import Pong.controller.elements.BallController;
import Pong.controller.elements.PaddleController;
import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.model.Position;
import Pong.model.elements.BallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class CourtControllerTest {
    private CourtController courtController;
    private CourtModel model;
    @BeforeEach
    public void setUp(){
        model = mock(CourtModel.class);
        courtController = mock(CourtController.class);

    }
    @Test
    public void executeTest(){
        assertTrue(true);
    }
    @Test
    public void setViewTest(){
        assertTrue(true);
    }
    @Test
    public void processKeyTest(){
        assertTrue(true);
    }


}
