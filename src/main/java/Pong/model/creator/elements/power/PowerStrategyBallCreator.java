package Pong.model.creator.elements.power;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.PowerStrategy;
import Pong.model.game.elements.power.ReflectionPower;
import Pong.model.game.elements.power.SpeedPower;
import Pong.model.game.elements.power.TeleportPower;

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
