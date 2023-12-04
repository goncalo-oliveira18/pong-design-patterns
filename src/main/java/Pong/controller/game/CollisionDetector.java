package Pong.controller.game;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;


public class CollisionDetector {
    private CourtModel model;
    List<CollisionObserver> collisionObservers;

    public CollisionDetector(CourtModel model) {
        this.model = model;
        collisionObservers = new ArrayList<>();
    }
    public void addCollisionObserver(CollisionObserver collisionObserver){
        collisionObservers.add(collisionObserver);
    }
    public List<CollisionObserver> getObservers(){return collisionObservers;}
    public void checkBallColisions() {
        for (BallModel ball : model.getBalls()) {
            checkPaddleCollisions(ball);
            checkPowerBoxBallCollisions(ball);
            checkPowerBoxPaddleCollisions(ball);
            checkPointOne(ball);
            checkPointTwo(ball);
        }
    }
   private void checkPaddleCollisions(BallModel ball){
        for (PaddleModel paddle : model.getPaddles()) {
            if (ball.collision(paddle)) {
                for(CollisionObserver collisionObserver : collisionObservers){
                    collisionObserver.onBallHitPaddle(ball, paddle);
                }
            }
        }
    }
    private void checkPowerBoxBallCollisions(BallModel ball) {
        for (PowerBoxBallModel powerBox : model.getPowerBoxesBall()) {
            if (ball.collision(powerBox)) {
                for(CollisionObserver collisionObserver : collisionObservers){
                    collisionObserver.onBallHitPowerBoxBall(powerBox,ball);
                }
            }
        }
    }
    private void checkPowerBoxPaddleCollisions(BallModel ball) {
        for (PowerBoxPaddleModel powerBox : model.getPowerBoxesPaddle()) {
            if(ball.collision(powerBox)) {
                for (CollisionObserver collisionObserver : collisionObservers) {
                    collisionObserver.onBallHitPowerBoxPaddle(powerBox);
                }
            }
        }
    }
    private void checkPointOne(BallModel ball) {
        if (ball.getPosition().getX() <= 0) {
            for(CollisionObserver collisionObserver : collisionObservers){
                collisionObserver.onBallHitLeftSide();
            }
        }
    }
    private void checkPointTwo(BallModel ball) {
        if (ball.getPosition().getX() >= CourtModel.getCourtWidth() - ball.getWidth())
        {
            for(CollisionObserver collisionObserver : collisionObservers){
                collisionObserver.onBallHitRightSide();
            }
        }
    }
}
