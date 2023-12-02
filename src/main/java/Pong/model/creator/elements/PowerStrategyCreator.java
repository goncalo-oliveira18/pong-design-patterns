package Pong.model.creator.elements;

import Pong.model.CourtModel;
import Pong.model.elements.*;

public class PowerStrategyCreator {
    public PowerStrategyCreator(){
    }

    public PowerStrategy createPowerStrategy(int option){
        if(option == 0) return createReflectionPower();
        else if(option == 1)return createSpeedPower();
       // else if(option == 2)return createInvertPower();
        else return createTeleportPower();
    }
    public PowerStrategy createReflectionPower(){
        return new ReflectionPower();
    }
    public PowerStrategy createSpeedPower(){
        return new SpeedPower();
    }
    public PowerStrategy createTeleportPower(){
        return new TeleportPower();
    }
    public PowerStrategy createInvertPower(){
        return new InvertPower();
    }
}
