package Pong.model.creator.factory;

import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.creator.elements.PowerBoxCreator;

public class RandomCourtFactory extends CourtFactory{
    private PowerBoxCreator powerBoxCreator;
    private CourtModel courtModel;
    private MyRandom random;

    public RandomCourtFactory(CourtModel courtModel){
        this.courtModel = courtModel;
        random = new MyRandom();
        powerBoxCreator= new PowerBoxCreator(random, courtModel);
    }
    @Override
    public void createElements() {
        powerBoxCreator.create(courtModel.getPowerBoxes());
    }
}
