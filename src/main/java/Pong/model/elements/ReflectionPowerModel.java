package Pong.model.elements;

public class ReflectionPowerModel implements PowerStrategyModel {
    public ReflectionPowerModel(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setXDirection(-1 * ball.getXDirection());
        ball.setYDirection(-1 * ball.getYDirection());
    }
}
