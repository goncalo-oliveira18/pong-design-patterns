package Pong.model.creator.factory;

import Pong.MyRandom;
import Pong.model.game.CourtModel;
import Pong.model.creator.elements.power.PowerBoxBallCreator;
import Pong.model.creator.elements.power.PowerBoxPaddleCreator;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class CourtRandomFactory extends RandomFactory {
    private PowerBoxBallCreator powerBoxBallCreator;
    private PowerBoxPaddleCreator powerBoxPaddleCreator;
    private CourtModel courtModel;
    private MyRandom random;

    public CourtRandomFactory(CourtModel courtModel){
        this.courtModel = courtModel;
        random = new MyRandom();
        powerBoxBallCreator= new PowerBoxBallCreator(random);
        powerBoxPaddleCreator= new PowerBoxPaddleCreator(random);
    }

    public boolean isAvailable(PowerBoxModel<?> powerBox1, List<PowerBoxBallModel> powerBoxBallList, List<PowerBoxPaddleModel> powerBoxPaddleList){
        if(powerBoxBallList.size() + powerBoxPaddleList.size() >= CourtModel.getMaxNumberOfPowerBoxes())return false;
        for(PowerBoxModel<?> powerBox2 : powerBoxBallList){
            if(powerBox1.collision(powerBox2)){
                return false;
            }
        }
        for(PowerBoxModel<?> powerBox2 : powerBoxPaddleList){
            if(powerBox1.collision(powerBox2)){
                return false;
            }
        }
        return true;
    }
    @Override
    public void createElements() {
        int option = random.nextInt(0, 2);
        if(option == 0){
            List<PowerBoxBallModel> powerBoxBallList = new ArrayList<>();
            powerBoxBallCreator.create(powerBoxBallList);
            for(PowerBoxBallModel powerBox : powerBoxBallList){
                if(isAvailable(powerBox, courtModel.getPowerBoxesBall(), courtModel.getPowerBoxesPaddle())){
                    courtModel.getPowerBoxesBall().add(powerBox);
                }
            }
        }
        else{
            List<PowerBoxPaddleModel> powerBoxPaddleList = new ArrayList<>();
            powerBoxPaddleCreator.create(powerBoxPaddleList);
            for(PowerBoxPaddleModel powerBox : powerBoxPaddleList){
                if(isAvailable(powerBox, courtModel.getPowerBoxesBall(), courtModel.getPowerBoxesPaddle())){
                    courtModel.getPowerBoxesPaddle().add(powerBox);
                }
            }
        }
    }
}
