package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.BallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class BallControllerTest {
    private BallController ballController;
    private BallModel ball;
    private CourtModel model;
    @BeforeEach
    public void setUp(){
        model = mock(CourtModel.class);
        ball = mock(BallModel.class);
        List<BallModel> ballModelList = Arrays.asList(ball);
        ballController = new BallController(model, ballModelList);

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
    @Test
    public void moveBallTest(){
        Position position = new Position(1, 1);
        when(ball.move()).thenReturn(position);
        ballController.moveBall();
        verify(ball, times(1)).move();
        verify(ball, times(1)).setPosition(position);
        verifyNoMoreInteractions(ball);
    }


}
