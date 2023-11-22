package Pong.model.elements;

import com.googlecode.lanterna.graphics.TextGraphics;

public class PowerboxModel extends ElementModel {
    private final PowerStrategyModel strategy;

    public PowerboxModel(PowerStrategyModel strategy){
        this.strategy = strategy;
    }

    public void applyPower(BallModel ball){
        strategy.applyPower(ball);
    }

}
