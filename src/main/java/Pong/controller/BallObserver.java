package Pong.controller;

import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;

public interface BallObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle();
    void onBallHitPowerBoxBall(PowerBoxBallModel powerBox);
    void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox);
}