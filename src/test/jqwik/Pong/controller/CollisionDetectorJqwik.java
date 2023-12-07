package Pong.controller;

import Pong.controller.game.CollisionDetector;
import Pong.controller.game.CollisionHandler;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import net.jqwik.api.*;
import net.jqwik.api.lifecycle.BeforeProperty;
import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.Provide;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

class CollisionDetectorJqwik {

    private BallModel ball;
    @Mock
    private CourtModel model;
    @Mock
    private CollisionHandler collisionHandler;
    private CollisionDetector collisionDetector;

    @BeforeProperty
    void setup() {
        MockitoAnnotations.openMocks(this);
        ball = new BallModel(0, 0, CourtModel.getBallDiameter());
        collisionDetector = new CollisionDetector(model, collisionHandler);
    }

    @Property
    void pointOneTest(@ForAll("rightSideCollisionPositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointOne(ball);
        verify(collisionHandler, times(1)).onBallHitRightSide();
        reset(collisionHandler);
    }

    @Property
    void pointTwoTest(@ForAll("leftSideCollisionPositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointTwo(ball);
        verify(collisionHandler, times(1)).onBallHitLeftSide();
        reset(collisionHandler);
    }
    @Property
    void noPointOneTest(@ForAll("noCollisionPositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointOne(ball);
        verify(collisionHandler, times(0)).onBallHitRightSide();
        reset(collisionHandler);
    }

    @Property
    void noPointTwoTest(@ForAll("noCollisionPositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointTwo(ball);
        verify(collisionHandler, times(0)).onBallHitLeftSide();
        reset(collisionHandler);
    }

    @Provide
    Arbitrary<Position> leftSideCollisionPositions() {
        return Combinators.combine(
                Arbitraries.integers().lessOrEqual(0),
                Arbitraries.integers().greaterOrEqual(0)).as((x, y) -> new Position(x, y));
    }

    @Provide
    Arbitrary<Position> rightSideCollisionPositions() {
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(CourtModel.getCourtWidth() - CourtModel.getBallDiameter()),
                Arbitraries.integers().greaterOrEqual(0)).as((x, y) -> new Position(x, y));
    }

    @Provide
    Arbitrary<Position> noCollisionPositions() {
        return Combinators.combine(
                Arbitraries.integers().between(1, CourtModel.getCourtWidth() - ball.getWidth() - 1),
                Arbitraries.integers().greaterOrEqual(0)).as((x, y) -> new Position(x, y));

    }


}
