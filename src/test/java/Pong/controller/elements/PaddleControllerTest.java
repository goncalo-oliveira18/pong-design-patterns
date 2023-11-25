package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.controller.elements.PaddleController;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class PaddleControllerTest {
    private PaddleController paddleController1;
    private List<PaddleModel> paddleModelList;
    private PaddleModel paddleModel;

    @BeforeEach
    public void setUp(){
        paddleModel = Mockito.mock(PaddleModel.class);
        paddleModelList = Arrays.asList(paddleModel);
        CourtModel model = Mockito.mock(CourtModel.class);
        GUI gui = mock(GUI.class);
        paddleController1=new PaddleController(model, gui, paddleModelList);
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
    public void movePaddleTest() {
        PaddleController paddleControllerSpy = spy(paddleController1);
        Position validPosition = new Position(1, 1);
        doReturn(true).when(paddleControllerSpy).canPaddleMove(validPosition);
        paddleControllerSpy.movePaddle(validPosition, paddleModelList.get(0));

        verify(paddleControllerSpy, times(1)).movePaddle(validPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).canPaddleMove(validPosition);
        verify(paddleModel, times(1)).setPosition(validPosition);

        Position invalidPosition = new Position(2, 2);

        doReturn(false).when(paddleControllerSpy).canPaddleMove(invalidPosition);
        paddleControllerSpy.movePaddle(invalidPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).movePaddle(invalidPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).canPaddleMove(invalidPosition);
        verify(paddleModel, times(0)).setPosition(invalidPosition);
    }
}

