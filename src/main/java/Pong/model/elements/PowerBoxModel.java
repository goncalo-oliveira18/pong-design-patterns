package Pong.model.elements;

public class PowerBoxModel extends ElementModel {
    private final PowerStrategy strategy;

    public PowerBoxModel(PowerStrategy strategy){
        this.strategy = strategy;
    }

    public void applyPower(BallModel ball){
        strategy.applyPower(ball);
    }

}

