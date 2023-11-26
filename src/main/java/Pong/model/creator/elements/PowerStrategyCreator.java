package Pong.model.creator.elements;

import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;

public class PowerStrategyCreator {
    public PowerStrategyCreator(){}

    public PowerStrategy createPowerStrategy(int option){
        if(option == 0) return createReflectionPower();
        else return createSpeedPower();
    }
    public PowerStrategy createReflectionPower(){
        return new ReflectionPower();
    }

    public PowerStrategy createSpeedPower(){
        return new SpeedPower();
    }
}
