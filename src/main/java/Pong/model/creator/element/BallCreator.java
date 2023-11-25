package Pong.model.creator.element;

import Pong.model.CourtModel;
import Pong.model.elements.BallModel;

public class BallCreator extends ElementCreator<BallModel> {
    private int numberOfBalls = 1;

    @Override
    public BallModel create() {
        for(int i = 1; i <= numberOfBalls; i++){
            return new BallModel((CourtModel.getCourtWidth()/2)-(CourtModel.getBallDiameter()/2),(CourtModel.getCourtHeight()/2)-(CourtModel.getBallDiameter()/2),CourtModel.getBallDiameter(), CourtModel.getBallDiameter());
        }
        return null;
    }
}
