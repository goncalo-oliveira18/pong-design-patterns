package Pong.model.creator.elements;

import Pong.model.CourtModel;
import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;
import Pong.model.elements.TeleportPower;

public class PowerStrategyCreator {
    private CourtModel courtModel;
    public PowerStrategyCreator(CourtModel courtModel){
        this.courtModel = courtModel;
    }

    public PowerStrategy createPowerStrategy(int option){
        if(option == 0) return createReflectionPower();
        else if(option == 1)return createSpeedPower();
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
}
