package Pong.model.creator.factory;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.creator.elements.BallCreator;
import Pong.model.creator.elements.PaddleCreator;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class DefaultCourtFactory{
    private BallCreator ballCreator;
    private PaddleCreator paddleCreator;

    public DefaultCourtFactory(){
        ballCreator = new BallCreator();
        paddleCreator = new PaddleCreator();
    }
    public CourtModel createModel() {
        CourtModel courtModel = new CourtModel();
        ballCreator.create(courtModel.getBalls());
        paddleCreator.create(courtModel.getPaddles());
        return courtModel;
    }
}
