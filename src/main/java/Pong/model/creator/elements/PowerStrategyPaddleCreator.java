package Pong.model.creator.elements;

import Pong.model.elements.*;

public class PowerStrategyPaddleCreator implements PowerStrategyCreator<PaddleModel> {
    @Override
    public PowerStrategy<PaddleModel> createPowerStrategy(int option) {
        return createInvertPower();
    }

    public PowerStrategy<PaddleModel> createInvertPower(){
        return new InvertPower();
    }
}
