package Pong.model.game;

import Pong.model.Model;
import Pong.model.creator.factory.CourtFactory;

public class PlayModel extends Model {
    private boolean restartedFlag;
    private CourtFactory courtFactory;
    private CourtModel courtModel;
    private ScoreBoardModel scoreBoardModel;
    public PlayModel(CourtFactory courtFactory){
        this.courtFactory = courtFactory;
        restartCourtModel();
        restartedFlag = false;
    }
    public void restartCourtModel(){
        courtModel = courtFactory.createModel();
        restartedFlag = true;
    }
    public boolean getRestartedFlag(){return restartedFlag;}
    public void setRestartedFlagFalse(){restartedFlag = false;}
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
