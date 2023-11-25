package Pong.model.creator.element;

import Pong.MyRandom;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerStrategy;

public class PowerBoxCreator extends ElementCreator<PowerBoxModel> {
    private PowerStrategy powerStrategy;
    private PowerStrategyCreator powerStrategyCreator;
    private MyRandom random;
    public PowerBoxCreator(MyRandom random){
        this.random = random;
        powerStrategyCreator = new PowerStrategyCreator();
    }
    @Override
    public PowerBoxModel create() {
        int option = random.nextInt() % 2;
        powerStrategy = powerStrategyCreator.createPowerStrategy(option);
        return new PowerBoxModel(x, y, width, height, powerStrategy);
    }
}
