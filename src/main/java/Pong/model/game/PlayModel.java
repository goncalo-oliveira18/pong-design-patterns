package Pong.model.game;

import Pong.model.Model;
import Pong.model.creator.factory.CourtFactory;

public class PlayModel extends Model {
    private CourtFactory courtFactory;
    private CourtModel courtModel;
    private ScoreBoardModel scoreBoardModel;
    public PlayModel(CourtFactory courtFactory){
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
