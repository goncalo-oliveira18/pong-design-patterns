package Pong.model.creator.factory;

import Pong.model.CourtModel;
import Pong.model.creator.elements.BallCreator;
import Pong.model.creator.elements.PaddleCreator;

public class DefaultCourtFactory extends CourtFactory{
    private BallCreator ballCreator;
    private PaddleCreator paddleCreator;

    public DefaultCourtFactory(CourtModel courtModel){
        super(courtModel);
        ballCreator = new BallCreator();
        paddleCreator = new PaddleCreator();
    }
    @Override
    public void createElements() {
        ballCreator.create(courtModel.getBalls());
        paddleCreator.create(courtModel.getPaddles());
    }
}
