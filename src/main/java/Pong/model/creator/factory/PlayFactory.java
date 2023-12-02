package Pong.model.creator.factory;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.PlayModel;
import Pong.model.ScoreBoardModel;

public class PlayFactory() {
    public PlayFactory(){}
    public PlayModel createPlayModel(GUI gui){
        PlayModel playModel = new PlayModel(new DefaultCourtFactory());
        playModel.setScoreBoardModel(new ScoreBoardModel());
        return playModel;
    }
}
