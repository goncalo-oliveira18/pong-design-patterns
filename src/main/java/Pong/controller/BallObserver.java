package Pong.controller;

import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxBallModel;

public interface BallObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle();
    void onBallHitPowerBox(PowerBoxBallModel powerBox, PaddleModel paddle);
}