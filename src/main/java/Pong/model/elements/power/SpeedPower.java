package Pong.model.elements.power;

import Pong.model.elements.BallModel;

public class SpeedPower implements PowerStrategy<BallModel> {
    private int multiplier = 2;

    public SpeedPower(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setSpeed(ball.getSpeed() * multiplier);
    }
}
