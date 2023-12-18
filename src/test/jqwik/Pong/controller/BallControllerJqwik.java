package Pong.controller;

import Pong.controller.game.elements.BallController;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import net.jqwik.api.*;
import net.jqwik.api.lifecycle.BeforeProperty;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class BallControllerJqwik {
    private BallController ballController;
    @Mock
    private CourtModel model;
    @Mock
    private BallModel ballModel1;
    @Mock
    private BallModel ballModel2;
    @Mock
    private BallModel ballModel3;
    @BeforeProperty
    void setup() {
        MockitoAnnotations.openMocks(this);
        when(model.getBalls()).thenReturn(Arrays.asList(ballModel3, ballModel2, ballModel1));
        ballController = new BallController(model);
    }

    @Property
    void checkBallUpperCollisions1(@ForAll("UpperCollisionBalls") BallModel ball){
        int dirX = ball.getXDirection();
        ball.setYDirection(-1);
        ballController.checkYColisions(ball);
        assertEquals(dirX, ball.getXDirection());
        assertEquals(1, ball.getYDirection());
    }
    @Property
    void checkBallUpperCollisions2(@ForAll("UpperCollisionBalls") BallModel ball){
        int dirX = ball.getXDirection();
        ball.setYDirection(1);
        ballController.checkYColisions(ball);
        assertEquals(dirX, ball.getXDirection());
        assertEquals(-1, ball.getYDirection());
    }
    @Property
    void checkBallLowerCollisions1(@ForAll("LowerCollisionBalls") BallModel ball){
        int dirX = ball.getXDirection();
        ball.setYDirection(-1);
        ballController.checkYColisions(ball);
        assertEquals(dirX, ball.getXDirection());
        assertEquals(1, ball.getYDirection());
    }
    @Property
    void checkBallLowerCollisions2(@ForAll("LowerCollisionBalls") BallModel ball){
        int dirX = ball.getXDirection();
        ball.setYDirection(1);
        ballController.checkYColisions(ball);
        assertEquals(dirX, ball.getXDirection());
        assertEquals(-1, ball.getYDirection());
    }
    @Property
    void checkBallNoCollisions(@ForAll("NoCollisionBalls") BallModel ball){
        int dirX = ball.getXDirection();
        int dirY = ball.getYDirection();
        ballController.checkYColisions(ball);
        assertEquals(dirX, ball.getXDirection());
        assertEquals(dirY, ball.getYDirection());
    }



    @Provide
    Arbitrary<BallModel> UpperCollisionBalls(){
            return Combinators.combine(
            Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().lessOrEqual(0)).as((x, y) -> new BallModel(x, y, CourtModel.getBallDiameter()));
    }

    @Provide
    Arbitrary<BallModel> LowerCollisionBalls(){
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().greaterOrEqual(CourtModel.getCourtHeight()-CourtModel.getBallDiameter())).as((x, y) -> new BallModel(x, y, CourtModel.getBallDiameter()));
    }

    @Provide
    Arbitrary<BallModel> NoCollisionBalls(){
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().between(1, CourtModel.getCourtHeight()-CourtModel.getBallDiameter() - 1)).as((x, y) -> new BallModel(x, y, CourtModel.getBallDiameter()));
    }


}

