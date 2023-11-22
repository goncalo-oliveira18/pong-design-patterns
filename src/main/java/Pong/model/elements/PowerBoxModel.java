package Pong.model.elements;

public class PowerBoxModel extends ElementModel {
    private final PowerStrategyModel strategy;

    public PowerBoxModel(PowerStrategyModel strategy){
        this.strategy = strategy;
    }

    public void applyPower(BallModel ball){
        strategy.applyPower(ball);
    }

}
