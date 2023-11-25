package Pong.model.creator.factory;

import Pong.model.CourtModel;
import Pong.model.creator.elements.PowerBoxCreator;

public class RandomCourtFactory extends CourtFactory{
    private PowerBoxCreator powerBoxCreator;

    public RandomCourtFactory(CourtModel courtModel){
        super(courtModel);
    }
    @Override
    public void createElements() {
        powerBoxCreator.create(courtModel.getPowerBoxes());
    }
}
