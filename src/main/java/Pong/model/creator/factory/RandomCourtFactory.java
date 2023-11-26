package Pong.model.creator.factory;

import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.creator.elements.PowerBoxCreator;

public class RandomCourtFactory extends CourtFactory{
    private PowerBoxCreator powerBoxCreator;

    public RandomCourtFactory(CourtModel courtModel){
        super(courtModel);
        powerBoxCreator= new PowerBoxCreator(new MyRandom());
    }
    @Override
    public void createElements() {
        powerBoxCreator.create(courtModel.getPowerBoxes());
    }
}
