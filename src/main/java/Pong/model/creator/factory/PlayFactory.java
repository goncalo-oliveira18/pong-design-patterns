package Pong.model.creator.factory;

import Pong.model.PlayModel;
import Pong.model.ScoreBoardModel;

public class PlayFactory {
    public PlayFactory(){}
    public PlayModel createModel(){
        PlayModel playModel = new PlayModel(new DefaultCourtFactory());
        playModel.setScoreBoardModel(new ScoreBoardModel());
        return playModel;
    }
}
