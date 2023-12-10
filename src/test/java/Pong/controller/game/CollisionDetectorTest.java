package Pong.controller.game;

import Pong.controller.game.CollisionHandler;
import Pong.model.game.CourtModel;
import Pong.controller.game.CollisionDetector;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.SpikeModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CollisionDetectorTest {
    private CollisionDetector collisionDetector;
    private BallModel ballCollision;
    private BallModel ballNoCollision;
    private CourtModel model;
    private CollisionHandler collisionHandler;

    @BeforeEach
    void setUp(){
        model = mock(CourtModel.class);
        collisionHandler = mock(CollisionHandler.class);
        collisionDetector = new CollisionDetector(model, collisionHandler);
        ballCollision = mock(BallModel.class);
        ballNoCollision = mock(BallModel.class);

    }
    @Test
    void checkPaddleCollisionsTest(){
        PaddleModel paddle = mock(PaddleModel.class);
        when(model.getPaddles()).thenReturn(Arrays.asList(paddle));
        when(ballCollision.collision(paddle)).thenReturn(true);
        when(ballNoCollision.collision(paddle)).thenReturn(false);
        collisionDetector.checkPaddleCollisions(ballCollision);
        verify(collisionHandler, times(1)).onBallHitPaddle(ballCollision, paddle);
        collisionDetector.checkPaddleCollisions(ballNoCollision);
        verifyNoMoreInteractions(collisionHandler);
    }

    @Test
    void checkPowerBoxBallCollisionsTest(){

        PowerBoxBallModel powerBox = mock(PowerBoxBallModel.class);
        when(model.getPowerBoxesBall()).thenReturn(Arrays.asList(powerBox));
        when(ballCollision.collision(powerBox)).thenReturn(true);
        when(ballNoCollision.collision(powerBox)).thenReturn(false);
        collisionDetector.checkPowerBoxBallCollisions(ballCollision);
        verify(collisionHandler, times(1)).onBallHitPowerBoxBall(powerBox, ballCollision);
        collisionDetector.checkPowerBoxBallCollisions(ballNoCollision);
        verifyNoMoreInteractions(collisionHandler);

    }
    @Test
    void checkPowerBoxPaddleCollisionsTest(){
        PowerBoxPaddleModel powerBox = mock(PowerBoxPaddleModel.class);
        when(model.getPowerBoxesPaddle()).thenReturn(Arrays.asList(powerBox));
        when(ballCollision.collision(powerBox)).thenReturn(true);
        when(ballNoCollision.collision(powerBox)).thenReturn(false);
        collisionDetector.checkPowerBoxPaddleCollisions(ballCollision);
        verify(collisionHandler, times(1)).onBallHitPowerBoxPaddle(powerBox);
        collisionDetector.checkPowerBoxBallCollisions(ballNoCollision);
        verifyNoMoreInteractions(collisionHandler);
    }
    @Test
    void checkSpikeCollisionTest(){
        SpikeModel spike1 = mock(SpikeModel.class);
        SpikeModel spike2 = mock(SpikeModel.class);
        when(model.getSpikes()).thenReturn(Arrays.asList(spike1, spike2));
        when(ballCollision.collision(spike1)).thenReturn(true);
        when(ballCollision.collision(spike2)).thenReturn(true);
        when(ballNoCollision.collision(spike1)).thenReturn(false);
        when(ballNoCollision.collision(spike2)).thenReturn(false);
        collisionDetector.checkSpikeCollisions(ballCollision);
        verify(collisionHandler, times(2)).onBallHitSpike();
        reset(collisionHandler);
        collisionDetector.checkSpikeCollisions(ballNoCollision);
        verify(collisionHandler, times(0)).onBallHitSpike();
        verifyNoMoreInteractions(collisionHandler);

    }
    @Test
    void checkBallCollisions(){
        when(model.getBalls()).thenReturn(Arrays.asList(ballCollision, ballNoCollision));
        CollisionDetector collisionDetectorSpy = spy(collisionDetector);
        doNothing().when(collisionDetectorSpy).checkPaddleCollisions(ballCollision);
        doNothing().when(collisionDetectorSpy).checkPowerBoxBallCollisions(ballCollision);
        doNothing().when(collisionDetectorSpy).checkPowerBoxPaddleCollisions(ballCollision);
        doNothing().when(collisionDetectorSpy).checkPointOne(ballCollision);
        doNothing().when(collisionDetectorSpy).checkPointTwo(ballCollision);
        doNothing().when(collisionDetectorSpy).checkSpikeCollisions(ballCollision);

        doNothing().when(collisionDetectorSpy).checkPaddleCollisions(ballNoCollision);
        doNothing().when(collisionDetectorSpy).checkPowerBoxBallCollisions(ballNoCollision);
        doNothing().when(collisionDetectorSpy).checkPowerBoxPaddleCollisions(ballNoCollision);
        doNothing().when(collisionDetectorSpy).checkPointOne(ballNoCollision);
        doNothing().when(collisionDetectorSpy).checkPointTwo(ballNoCollision);
        doNothing().when(collisionDetectorSpy).checkSpikeCollisions(ballNoCollision);

        collisionDetectorSpy.checkBallCollisions();
        verify(collisionDetectorSpy, times(1)).checkBallCollisions();

        verify(collisionDetectorSpy,times(1)).checkPaddleCollisions(ballCollision);
        verify(collisionDetectorSpy,times(1)).checkPowerBoxBallCollisions(ballCollision);
        verify(collisionDetectorSpy,times(1)).checkPowerBoxPaddleCollisions(ballCollision);
        verify(collisionDetectorSpy,times(1)).checkPointOne(ballCollision);
        verify(collisionDetectorSpy,times(1)).checkPointTwo(ballCollision);
        verify(collisionDetectorSpy,times(1)).checkSpikeCollisions(ballCollision);

        verify(collisionDetectorSpy,times(1)).checkPaddleCollisions(ballNoCollision);
        verify(collisionDetectorSpy,times(1)).checkPowerBoxBallCollisions(ballNoCollision);
        verify(collisionDetectorSpy,times(1)).checkPowerBoxPaddleCollisions(ballNoCollision);
        verify(collisionDetectorSpy,times(1)).checkPointOne(ballNoCollision);
        verify(collisionDetectorSpy,times(1)).checkPointTwo(ballNoCollision);
        verify(collisionDetectorSpy,times(1)).checkSpikeCollisions(ballNoCollision);

        verifyNoMoreInteractions(collisionDetectorSpy);
    }


}