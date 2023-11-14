package Pong.elements;

import com.googlecode.lanterna.graphics.TextGraphics;

public class Powerbox extends Element{
    private final PowerStrategy strategy;

    public Powerbox(PowerStrategy strategy){
        this.strategy = strategy;
    }

    public void applyPower(Ball ball){
        strategy.applyPower(ball);
    }
    @Override
    public void draw(TextGraphics graphics) {

    }
}
