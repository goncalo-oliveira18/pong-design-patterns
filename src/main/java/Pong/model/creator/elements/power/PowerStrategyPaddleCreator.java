package Pong.model.creator.elements.power;

import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.EnlargePower;
import Pong.model.game.elements.power.InvertPower;
import Pong.model.game.elements.power.PowerStrategy;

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
