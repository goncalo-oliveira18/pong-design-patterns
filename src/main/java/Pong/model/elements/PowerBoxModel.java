package Pong.model.elements;

public class PowerBoxModel extends ElementModel {
    protected final PowerStrategy strategy;

    public PowerBoxModel(int x, int y, int width, int height, PowerStrategy strategy){
        super(x, y, width, height);
        this.strategy = strategy;
    }
    public PowerStrategy getPowerStrategy(){
        return strategy;
    }
    public void applyPower(BallModel ball){
        strategy.applyPower(ball);
    }

}

