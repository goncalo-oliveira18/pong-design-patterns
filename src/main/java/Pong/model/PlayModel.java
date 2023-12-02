package Pong.model;

import Pong.model.creator.factory.CourtFactory;

public class PlayModel {
    private CourtFactory courtFactory;
    private CourtModel courtModel;
    private ScoreBoardModel scoreBoardModel;
    public PlayModel(CourtFactory courtFactory){
        this.courtFactory = courtFactory;
        courtFactory.createElements();
    }
    public CourtModel getCourtModel(){
        return new CourtModel();
    }
    public ScoreBoardModel getScoreBoardModel(){
        return new ScoreBoardModel();
    }
    public void setScoreBoardModel(ScoreBoardModel scoreBoardModel){
        this.scoreBoardModel = scoreBoardModel;
    }
}
