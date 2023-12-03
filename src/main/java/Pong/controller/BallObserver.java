package Pong.controller;

import Pong.model.elements.PowerBoxBallModel;
import Pong.model.elements.PowerBoxPaddleModel;

public interface BallObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle();
    void onBallHitPowerBoxBall(PowerBoxBallModel powerBox);
    void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox);
}