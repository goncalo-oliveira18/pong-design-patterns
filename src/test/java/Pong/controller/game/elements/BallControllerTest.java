package Pong.controller.game.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.BallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BallControllerTest {
    private BallController ballController;
    private BallModel ball;
    private PaddleModel paddle;
    private CourtModel model;
    @BeforeEach
    public void setUp(){
        model = mock(CourtModel.class);
        ball = mock(BallModel.class);
        List<BallModel> ballModelList = Arrays.asList(ball);
        when(model.getBalls()).thenReturn(ballModelList);
        ballController = new BallController(model);
        paddle=mock(PaddleModel.class);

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
    @Test
    public void calculatePenetration(){
        when(ball.getPosition()).thenReturn(new Position(105, 105));
        when(paddle.getPosition()).thenReturn(new Position(100, 100));
        when(paddle.getWidth()).thenReturn(20);
        when(paddle.getHeight()).thenReturn(5);
        int penetrationDepth = ballController.calculatePenetrationDepth(ball, paddle);
        assertEquals(0, penetrationDepth);


    }


}
