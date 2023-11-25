package Pong.model.creator.factory;

import Pong.model.CourtModel;
import Pong.model.creator.element.BallCreator;
import Pong.model.creator.element.PaddleCreator;
import Pong.model.elements.ElementModel;

import java.util.List;

public class DefaultCourtFactory extends CourtFactory{
    private BallCreator ballCreator;
    private PaddleCreator paddleCreator;

    public DefaultCourtFactory(CourtModel courtModel){
        super(courtModel);
    }
    @Override
    public void createElements() {
        ballCreator.create();
        paddleCreator.create();

    }
}
