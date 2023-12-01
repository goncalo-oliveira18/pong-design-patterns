package Pong.controller;

public interface BallObserver {
    void onBallHitLeftSide();
    void onBallHitRightSide();
    void onBallHitPaddle();
}