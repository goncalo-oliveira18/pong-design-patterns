package Pong.model.creator.elements.power;


import Pong.model.game.elements.ElementModel;
import Pong.model.game.elements.power.InvertPower;
import Pong.model.game.elements.power.PowerStrategy;

public interface PowerStrategyCreator<T extends ElementModel> {

    public PowerStrategy<T> createPowerStrategy(int option);
    public default PowerStrategy createInvertPower(){
        return new InvertPower();
    }
}
