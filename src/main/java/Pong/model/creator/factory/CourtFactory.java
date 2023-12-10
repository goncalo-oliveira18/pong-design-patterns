package Pong.model.creator.factory;

import Pong.model.creator.elements.SpikeCreator;
import Pong.model.game.CourtModel;
import Pong.model.creator.elements.BallCreator;
import Pong.model.creator.elements.PaddleCreator;

public class CourtFactory extends Factory<CourtModel>{
    private BallCreator ballCreator;
    private PaddleCreator paddleCreator;
    private SpikeCreator spikeCreator;

    public CourtFactory(){
        ballCreator = new BallCreator();
        paddleCreator = new PaddleCreator();
        spikeCreator = new SpikeCreator();
    }
    @Override
    public CourtModel createModel() {
        CourtModel courtModel = new CourtModel();
        ballCreator.create(courtModel.getBalls());
        paddleCreator.create(courtModel.getPaddles());
        spikeCreator.create(courtModel.getSpikes());
        return courtModel;
    }
}
