package Pong.model.elements;

public class SpeedPower implements PowerStrategy<BallModel> {
    private int multiplier = 2;

    public SpeedPower(){}
    @Override
    public void applyPower(BallModel ball) {
        ball.setSpeed(ball.getSpeed() * multiplier);
    }
}
