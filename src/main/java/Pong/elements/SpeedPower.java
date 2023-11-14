package Pong.elements;

public class SpeedPower implements PowerStrategy{
    private int multiplier = 2;

    public SpeedPower(){}
    @Override
    public void applyPower(Ball ball) {
        ball.setSpeed(ball.getSpeed() * multiplier);
    }
}
