package Pong.controller;

import Pong.model.elements.PowerBoxModel;

public interface BallObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle();
    void onBallHitPowerBox(PowerBoxModel powerBox);
}