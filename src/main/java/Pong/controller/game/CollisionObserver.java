package Pong.controller.game;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

public interface CollisionObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle(BallModel ball, PaddleModel paddle);
    void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball);
    void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox);
}