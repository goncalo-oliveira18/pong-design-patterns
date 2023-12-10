package Pong.controller.game;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.SpikeModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;


public class CollisionDetector {
    private CourtModel model;
    private CollisionHandler collisionHandler;

    public CollisionDetector(CourtModel model, CollisionHandler collisionHandler) {
        this.model = model;
        this.collisionHandler = collisionHandler;
    }
    public void checkBallCollisions() {
        for (BallModel ball : model.getBalls()) {
            checkPaddleCollisions(ball);
            checkPowerBoxBallCollisions(ball);
            checkPowerBoxPaddleCollisions(ball);
            checkPointOne(ball);
            checkPointTwo(ball);
            checkSpikeCollisions(ball);
        }
    }
   public void checkPaddleCollisions(BallModel ball){
        for (PaddleModel paddle : model.getPaddles()) {
            if (ball.collision(paddle)) {
                collisionHandler.onBallHitPaddle(ball, paddle);
            }
        }
    }
    public void checkSpikeCollisions(BallModel ball){
        for (SpikeModel spike : model.getSpikes()) {
            if (ball.collision(spike)) {
                System.out.println("aaaaaaaaaa");
                collisionHandler.onBallHitSpike();
            }
        }
    }
    public void checkPowerBoxBallCollisions(BallModel ball) {
        for (PowerBoxBallModel powerBox : model.getPowerBoxesBall()) {
            if (ball.collision(powerBox)) {
                collisionHandler.onBallHitPowerBoxBall(powerBox, ball);
            }
        }
    }
    public void checkPowerBoxPaddleCollisions(BallModel ball) {
        for (PowerBoxPaddleModel powerBox : model.getPowerBoxesPaddle()) {
            if(ball.collision(powerBox)) {
                collisionHandler.onBallHitPowerBoxPaddle(powerBox);
            }
        }
    }

    public void checkPointOne(BallModel ball) {
        if (ball.getPosition().getX() >= CourtModel.getCourtWidth() - ball.getWidth())
        {
            collisionHandler.onBallHitRightSide();
        }
    }
    public void checkPointTwo(BallModel ball) {
        if (ball.getPosition().getX() <= 0) {
            collisionHandler.onBallHitLeftSide();
        }
    }
}
