package Pong.model.elements;

public class SpeedPowerModel implements PowerStrategyModel {
    private int multiplier = 2;

    public SpeedPowerModel(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setSpeed(ball.getSpeed() * multiplier);
    }
}
