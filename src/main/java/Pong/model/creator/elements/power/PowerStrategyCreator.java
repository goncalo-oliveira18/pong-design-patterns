package Pong.model.creator.elements.power;

import Pong.model.elements.*;
import Pong.model.elements.power.InvertPower;
import Pong.model.elements.power.PowerStrategy;

public interface PowerStrategyCreator<T extends ElementModel> {

    public PowerStrategy<T> createPowerStrategy(int option);
    public default PowerStrategy createInvertPower(){
        return new InvertPower();
    }
}
