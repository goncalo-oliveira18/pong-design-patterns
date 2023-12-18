package Pong.controller.game.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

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
        when(model.getBalls()).thenReturn(ballModelList);
        ballController = new BallController(model);

    }
    @Test
    public void executeTest(){
        assertTrue(true);
    }

    @Test
    public void moveBallTest(){
        BallController ballControllerSpy = spy(ballController);
        Position position = new Position(1, 1);
        when(ball.move()).thenReturn(position);
        doNothing().when(ballControllerSpy).checkYColisions(any());
        ballControllerSpy.move();
        verify(ball, times(1)).move();
        verify(ball, times(1)).setPosition(position);
        verifyNoMoreInteractions(ball);
    }


}
