package Pong.model.creator.elements;

import Pong.model.elements.*;

public class PowerStrategyBallCreator implements PowerStrategyCreator<BallModel> {
    @Override
    public PowerStrategy<BallModel> createPowerStrategy(int option) {
        if(option == 0) return createReflectionPower();
        else if(option == 1)return createSpeedPower();
        else return createTeleportPower();
    }

    public PowerStrategy<BallModel> createReflectionPower(){
        return new ReflectionPower();
    }
    public PowerStrategy<BallModel> createSpeedPower(){
        return new SpeedPower();
    }
    public PowerStrategy<BallModel> createTeleportPower(){
        return new TeleportPower();
    }
}
