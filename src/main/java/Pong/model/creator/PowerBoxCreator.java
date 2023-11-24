package Pong.model.creator;

import Pong.MyRandom;
import Pong.controller.elements.PowerBoxController;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerStrategy;

import java.util.Random;

public class PowerBoxCreator extends ElementCreator<PowerBoxModel> {
    private PowerStrategy powerStrategy;
    private PowerStrategyCreator powerStrategyCreator;
    private MyRandom random;
    public PowerBoxCreator(MyRandom random){
        this.random = random;
    }
    @Override
    public PowerBoxModel create(int x, int y, int width, int height) {
        int option = random.nextInt() % 2;
        powerStrategyCreator = new PowerStrategyCreator(option);
        powerStrategy = powerStrategyCreator.createPowerStrategy();
        return new PowerBoxModel(x, y, width, height, powerStrategy);
    }
}
