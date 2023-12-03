package Pong.model;

import Pong.model.creator.factory.CourtFactory;
import Pong.model.creator.factory.DefaultCourtFactory;

public class PlayModel {
    private DefaultCourtFactory courtFactory;
    private CourtModel courtModel;
    private ScoreBoardModel scoreBoardModel;
    public PlayModel(DefaultCourtFactory courtFactory){
        this.courtFactory = courtFactory;
        restartCourtModel();
    }
    public void restartCourtModel(){
        courtModel = courtFactory.createModel();
    }
    public CourtModel getCourtModel(){
        return courtModel;
    }
    public ScoreBoardModel getScoreBoardModel(){
        return scoreBoardModel;
    }
    public void setScoreBoardModel(ScoreBoardModel scoreBoardModel){
        this.scoreBoardModel = scoreBoardModel;
    }
}
