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
    private int numberOfPowerBoxes = 5;
    private int maxNumberOfPowerBoxes = 6;

    public PowerBoxCreator(MyRandom random, CourtModel courtModel){
        this.random = random;
        powerStrategyCreator = new PowerStrategyCreator(courtModel);
    }

    public void isAvailable(PowerBoxModel powerBox1, List<PowerBoxModel> elementModelList){
        boolean occupied = false;
        if(elementModelList.size() >= maxNumberOfPowerBoxes)return;
        for(PowerBoxModel powerBox2 : elementModelList){
            if(powerBox1.collision(powerBox2)){
                occupied = true;
                break;
            }
        }
        if(!occupied){
            elementModelList.add(powerBox1);
        }
    }
    @Override
    public void create(List<PowerBoxModel> elementModelList) {
        for(int i = 1; i <= numberOfPowerBoxes; i++) {
            int option = random.nextInt() % 3;

            int randomX = random.nextInt() % CourtModel.getCourtWidth();
            if(randomX < 15 || randomX > CourtModel.getCourtWidth() - 15) continue;
            int randomY = random.nextInt() % CourtModel.getCourtHeight();
            if(randomY < 5 || randomY > CourtModel.getCourtHeight() - 5) continue;


            powerStrategy = powerStrategyCreator.createPowerStrategy(option);
            PowerBoxModel newPowerBox = new PowerBoxModel(randomX, randomY, CourtModel.getPowerBoxWidth(), CourtModel.getPowerBoxHeight(), powerStrategy);
            isAvailable(newPowerBox, elementModelList);
        }
    }
}
