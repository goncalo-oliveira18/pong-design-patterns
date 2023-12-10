package Pong.model.creator.factory;

import Pong.model.game.CourtModel;
import Pong.model.creator.elements.BallCreator;
import Pong.model.creator.elements.PaddleCreator;

public class CourtFactory extends Factory<CourtModel>{
    private BallCreator ballCreator;
    private PaddleCreator paddleCreator;

    public CourtFactory(){
        ballCreator = new BallCreator();
        paddleCreator = new PaddleCreator();
    }
    @Override
    public CourtModel createModel() {
        CourtModel courtModel = new CourtModel();
        ballCreator.create(courtModel.getBalls());
        paddleCreator.create(courtModel.getPaddles());
        return courtModel;
    }
}
