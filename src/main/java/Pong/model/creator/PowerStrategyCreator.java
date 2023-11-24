package Pong.model.creator;

import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;

import java.util.Random;

public class PowerStrategyCreator {
    private int option;
    public PowerStrategyCreator(int option){
        this.option = option;
    }

    public PowerStrategy createPowerStrategy(){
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
