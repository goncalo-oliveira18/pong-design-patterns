package Pong.controller.game;

import Pong.controller.game.elements.BallController;
import Pong.controller.game.elements.PowerBoxController;
import Pong.model.command.game.*;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class CollisionHandlerTest {
    private BallController ballController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    private PlayController playController;
    private CollisionHandler collisionHandler;
    @BeforeEach
    public void setUp(){
        ballController = mock(BallController.class);
        powerBoxController = mock(PowerBoxController.class);
        scoreBoardController = mock(ScoreBoardController.class);
        playController = mock(PlayController.class);
        collisionHandler = new CollisionHandler(ballController, powerBoxController, scoreBoardController, playController);
    }

    @Test
    public void onBallHitLeftSideTest(){
        collisionHandler.onBallHitLeftSide();
        verify(scoreBoardController, times(1)).getModel();
        verify(playController, times(1)).getModel();
        verify(scoreBoardController, times(1)).addCommand(any(RightScoreCommand.class));
        verify(playController, times(1)).addCommand(any(RestartCourtCommand.class));
        verifyNoMoreInteractions(scoreBoardController, playController);
    }
    @Test
    public void onBallHitRightSideTest(){
        collisionHandler.onBallHitRightSide();
        verify(scoreBoardController, times(1)).getModel();
        verify(playController, times(1)).getModel();
        verify(scoreBoardController, times(1)).addCommand(any(LeftScoreCommand.class));
        verify(playController, times(1)).addCommand(any(RestartCourtCommand.class));
        verifyNoMoreInteractions(scoreBoardController, playController);
    }
    @Test
    public void onBallHitPaddle(){
        PaddleModel paddle = mock(PaddleModel.class);
        BallModel ball = mock(BallModel.class);
        collisionHandler.onBallHitPaddle(ball, paddle);
        verify(ballController, times(1)).addCommand(any(InvertBallDirCommand.class));
        verify(playController, times(1)).addCommand(any(CreatePowerBoxCommand.class));
        assertEquals(paddle, collisionHandler.lastTouched);
        verify(ballController, times(1)).handleCollisionWithPaddle(ball, paddle);
        verifyNoMoreInteractions(ballController, playController);
    }

    @Test
    public void onBallHitPowerBoxBallTest(){
        PowerBoxBallModel powerBox = mock(PowerBoxBallModel.class);
        BallModel ball = mock(BallModel.class);
        collisionHandler.onBallHitPowerBoxBall(powerBox, ball);
        verify(powerBoxController, times(1)).addCommand(any(PowerBoxBallHitCommand.class));
        verify(powerBoxController, times(1)).addPowerBoxBallRemoval(powerBox);
        verifyNoMoreInteractions(powerBoxController);
    }

    @Test
    public void onBallHitPowerBoxPaddleTest(){
        PowerBoxPaddleModel powerBox = mock(PowerBoxPaddleModel.class);
        collisionHandler.onBallHitPowerBoxPaddle(powerBox);
        verify(powerBoxController, times(1)).addCommand(any(PowerBoxPaddleHitCommand.class));
        verify(powerBoxController, times(1)).addPowerBoxPaddleRemoval(powerBox);
        verifyNoMoreInteractions(powerBoxController);
    }
    @Test
    public void onPlayer1HitSpikeTest(){
        PaddleModel paddle = mock(PaddleModel.class);
        when(paddle.getColor()).thenReturn(TextColor.ANSI.BLUE);
        collisionHandler.lastTouched = paddle;
        collisionHandler.onBallHitSpike();
        verify(scoreBoardController, times(1)).getModel();
        verify(playController, times(1)).getModel();
        verify(scoreBoardController, times(1)).addCommand(any(RightScoreCommand.class));
        verify(playController, times(1)).addCommand(any(RestartCourtCommand.class));
        verifyNoMoreInteractions(scoreBoardController, playController);
    }

    @Test
    public void onPlayer2HitSpikeTest(){
        PaddleModel paddle = mock(PaddleModel.class);
        when(paddle.getColor()).thenReturn(TextColor.ANSI.RED);
        collisionHandler.lastTouched = paddle;
        collisionHandler.onBallHitSpike();
        verify(scoreBoardController, times(1)).getModel();
        verify(playController, times(1)).getModel();
        verify(scoreBoardController, times(1)).addCommand(any(LeftScoreCommand.class));
        verify(playController, times(1)).addCommand(any(RestartCourtCommand.class));
        verifyNoMoreInteractions(scoreBoardController, playController);
    }
}
