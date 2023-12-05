package Pong.controller;

import Pong.controller.game.CollisionObserver;
import Pong.model.game.CourtModel;
import Pong.controller.game.CollisionDetector;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.Position;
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
    private CollisionObserver one;
    private CollisionObserver two;
    private CollisionObserver three;

    @BeforeEach
    void setUp(){
        model = mock(CourtModel.class);
        collisionDetector = new CollisionDetector(model);
        ballCollision = mock(BallModel.class);
        ballNoCollision = mock(BallModel.class);
        one = mock(CollisionObserver.class);
        two = mock(CollisionObserver.class);
        three = mock(CollisionObserver.class);
        collisionDetector.addCollisionObserver(one);
        collisionDetector.addCollisionObserver(two);
        collisionDetector.addCollisionObserver(three);

    }
    @Test
    void checkPaddleCollisionsTest(){
        PaddleModel paddle = mock(PaddleModel.class);
        when(model.getPaddles()).thenReturn(Arrays.asList(paddle));
        when(ballCollision.collision(paddle)).thenReturn(true);
        when(ballNoCollision.collision(paddle)).thenReturn(false);
        collisionDetector.checkPaddleCollisions(ballCollision);
        verify(one, times(1)).onBallHitPaddle(ballCollision, paddle);
        verify(two, times(1)).onBallHitPaddle(ballCollision, paddle);
        verify(three, times(1)).onBallHitPaddle(ballCollision, paddle);
        collisionDetector.checkPaddleCollisions(ballNoCollision);
        verify(one, times(0)).onBallHitPaddle(ballNoCollision, paddle);
        verify(two, times(0)).onBallHitPaddle(ballNoCollision, paddle);
        verify(three, times(0)).onBallHitPaddle(ballNoCollision, paddle);
    }

    @Test
    void checkPowerBoxBallCollisionsTest(){
        PowerBoxBallModel powerBox = mock(PowerBoxBallModel.class);
        when(model.getPowerBoxesBall()).thenReturn(Arrays.asList(powerBox));
        when(ballCollision.collision(powerBox)).thenReturn(true);
        when(ballNoCollision.collision(powerBox)).thenReturn(false);
        collisionDetector.checkPowerBoxBallCollisions(ballCollision);
        verify(one, times(1)).onBallHitPowerBoxBall(powerBox, ballCollision);
        verify(two, times(1)).onBallHitPowerBoxBall(powerBox, ballCollision);
        verify(three, times(1)).onBallHitPowerBoxBall(powerBox, ballCollision);
        reset(one, two, three);
        collisionDetector.checkPowerBoxBallCollisions(ballNoCollision);
        verify(one, times(0)).onBallHitPowerBoxBall(any(), any());
        verify(two, times(0)).onBallHitPowerBoxBall(any(), any());
        verify(three, times(0)).onBallHitPowerBoxBall(any(), any());
    }
    @Test
    void checkPowerBoxPaddleCollisionsTest(){
        PowerBoxPaddleModel powerBox = mock(PowerBoxPaddleModel.class);
        when(model.getPowerBoxesPaddle()).thenReturn(Arrays.asList(powerBox));
        when(ballCollision.collision(powerBox)).thenReturn(true);
        when(ballNoCollision.collision(powerBox)).thenReturn(false);
        collisionDetector.checkPowerBoxPaddleCollisions(ballCollision);
        verify(one, times(1)).onBallHitPowerBoxPaddle(powerBox);
        verify(two, times(1)).onBallHitPowerBoxPaddle(powerBox);
        verify(three, times(1)).onBallHitPowerBoxPaddle(powerBox);
        reset(one, two, three);
        collisionDetector.checkPowerBoxBallCollisions(ballNoCollision);
        verify(one, times(0)).onBallHitPowerBoxPaddle(any());
        verify(two, times(0)).onBallHitPowerBoxPaddle(any());
        verify(three, times(0)).onBallHitPowerBoxPaddle(any());
    }

    @Test
    void checkPointTwoTest(){
        when(ballCollision.getPosition().getX()).thenReturn(CourtModel.getCourtWidth() - ballCollision.getWidth());
        when(ballCollision.getPosition()).thenReturn(new Position(CourtModel.getCourtWidth() - ballCollision.getWidth(), 0));
        when(ballCollision.getWidth()).thenReturn(CourtModel.getBallDiameter());

        collisionDetector.checkPointTwo(ballCollision);
        verify(one, times(1)).onBallHitRightSide();
        verify(two, times(1)).onBallHitRightSide();
        verify(three, times(1)).onBallHitRightSide();

    }
}