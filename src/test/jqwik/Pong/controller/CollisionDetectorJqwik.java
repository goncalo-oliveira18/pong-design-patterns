package Pong.controller;

import Pong.controller.game.CollisionDetector;
import Pong.controller.game.CollisionObserver;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.Position;
import net.jqwik.api.*;
import net.jqwik.api.lifecycle.BeforeProperty;
import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.Provide;

import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;

class CollisionDetectorJqwik {

    @Mock
    private CollisionObserver one;

    @Mock
    private CollisionObserver two;
    private BallModel ball;
    @Mock
    private CourtModel model;
    private CollisionDetector collisionDetector;

    @BeforeProperty
    void setup() {
        MockitoAnnotations.openMocks(this);
        ball = new BallModel(0, 0, CourtModel.getBallDiameter());
        // This runs before each property example
        // You can perform setup here
        collisionDetector = new CollisionDetector(model); // or initialize as needed
        collisionDetector.addCollisionObserver(one);
        collisionDetector.addCollisionObserver(two);
    }

    @Property
    void checkPointOneTest(@ForAll("leftSidePositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointOne(ball);
        verify(one, times(1)).onBallHitLeftSide();
        verify(two, times(1)).onBallHitLeftSide();
        reset(one, two);
    }

    @Property
    void checkPointTwoTest(@ForAll("rightSidePositions") Position position) {
        ball.setPosition(position);
        collisionDetector.checkPointTwo(ball);
        verify(one, times(1)).onBallHitRightSide();
        verify(two, times(1)).onBallHitRightSide();
        reset(one, two);
    }

    @Provide
    Arbitrary<Position> leftSidePositions() {
        return Arbitraries.integers().lessOrEqual(0).tuple2()
                .map(tuple -> new Position(tuple.get1(), tuple.get2()));
    }

    @Provide
    Arbitrary<Position> rightSidePositions() {
        return Arbitraries.integers().greaterOrEqual(CourtModel.getCourtWidth() - CourtModel.getBallDiameter()).tuple2()
                .map(tuple -> new Position(tuple.get1(), tuple.get2()));
    }
}
