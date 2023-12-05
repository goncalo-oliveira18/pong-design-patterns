package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;

public class SpeedPower implements PowerStrategy<BallModel> {
    private int multiplier = 2;

    public SpeedPower(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setSpeed(ball.getSpeed() * multiplier);
    }
}
