package Pong.model.creator.element;

import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;

import java.util.Random;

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
