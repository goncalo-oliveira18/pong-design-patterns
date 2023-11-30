package Pong.model.creator.factory;

import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;

public class InitialFactory {
    public CourtModel createCourt(){
        CourtModel courtModel = new CourtModel();
        courtModel.setScoreBoardModel(new ScoreBoardModel());
        return courtModel;
    }
}
