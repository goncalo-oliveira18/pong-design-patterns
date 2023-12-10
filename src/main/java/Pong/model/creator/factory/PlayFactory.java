package Pong.model.creator.factory;

import Pong.model.game.PlayModel;
import Pong.model.game.ScoreBoardModel;

public class PlayFactory extends Factory<PlayModel> {
    public PlayFactory(){}
    @Override
    public PlayModel createModel(){
        PlayModel playModel = new PlayModel(new CourtFactory());
        playModel.setScoreBoardModel(new ScoreBoardModel());
        return playModel;
    }
}
