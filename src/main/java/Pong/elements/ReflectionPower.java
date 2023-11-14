package Pong.elements;

public class ReflectionPower implements PowerStrategy{
    @Override
    public void applyPower(Ball ball) {
        ball.setXDirection(-1 * ball.getXDirection());
        ball.setYDirection(-1 * ball.getYDirection());
    }
}
