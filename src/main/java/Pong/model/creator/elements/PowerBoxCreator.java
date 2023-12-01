package Pong.model.creator.elements;

import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerStrategy;

import java.util.List;

public class PowerBoxCreator extends ElementCreator<PowerBoxModel> {
    private PowerStrategy powerStrategy;
    private PowerStrategyCreator powerStrategyCreator;
    private MyRandom random;
    private int numberOfPowerBoxes = 30;
    public PowerBoxCreator(MyRandom random){
        this.random = random;
        powerStrategyCreator = new PowerStrategyCreator();
    }
    @Override
    public void create(List<PowerBoxModel> elementModelList) {
        for(int i = 1; i <= numberOfPowerBoxes; i++) {
            int option = random.nextInt() % 2;
            int x = random.nextInt() % CourtModel.getCourtWidth();
            int y = random.nextInt() % CourtModel.getCourtHeight();
            powerStrategy = powerStrategyCreator.createPowerStrategy(option);
            elementModelList.add(new PowerBoxModel(x, y, CourtModel.getPowerBoxWidth(), CourtModel.getPowerBoxHeight(), powerStrategy));
        }
    }
}
