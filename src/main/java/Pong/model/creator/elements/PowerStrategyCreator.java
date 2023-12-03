package Pong.model.creator.elements;

import Pong.model.CourtModel;
import Pong.model.elements.*;

public interface PowerStrategyCreator<T extends ElementModel> {

    public  PowerStrategy<T> createPowerStrategy(int option);
    public default PowerStrategy createInvertPower(){
        return new InvertPower();
    }
}
