package Pong.model.creator.elements.power;

import Pong.model.elements.*;
import Pong.model.elements.power.EnlargePower;
import Pong.model.elements.power.InvertPower;
import Pong.model.elements.power.PowerStrategy;

public class PowerStrategyPaddleCreator implements PowerStrategyCreator<PaddleModel> {
    @Override
    public PowerStrategy<PaddleModel> createPowerStrategy(int option) {
        if(option == 0) return createInvertPower();
        else return createEnlargePower();
    }

    public PowerStrategy<PaddleModel> createInvertPower(){
        return new InvertPower();
    }
    public PowerStrategy<PaddleModel> createEnlargePower(){
        return new EnlargePower();
    }
}
