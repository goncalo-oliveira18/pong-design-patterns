package Pong.model.elements.power;

import Pong.model.elements.ElementModel;
import com.googlecode.lanterna.TextColor;

public abstract class PowerBoxModel<T extends ElementModel> extends ElementModel {
    protected final PowerStrategy<T> strategy;
    public PowerBoxModel(int x, int y, int width, int height, PowerStrategy<T> strategy) {
        super(x, y, width, height);
        this.strategy = strategy;
    }
    public PowerStrategy<T> getPowerStrategy(){
        return strategy;
    }
    public abstract void applyPower(T element);
    public abstract TextColor getColor();
}
