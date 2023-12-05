package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;

public class ReflectionPower implements PowerStrategy<BallModel> {
    public ReflectionPower(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setXDirection(-1 * ball.getXDirection());
        ball.setYDirection(-1 * ball.getYDirection());
    }
}
