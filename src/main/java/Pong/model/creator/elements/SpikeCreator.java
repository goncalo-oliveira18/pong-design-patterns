package Pong.model.creator.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.SpikeModel;

import java.util.List;

public class SpikeCreator extends ElementCreator<SpikeModel> {
    private int numberOfSpikes = 1;

    @Override
    public void create(List<SpikeModel> elementModelList) {
        for(int i = 1; i <= numberOfSpikes; i++){
            elementModelList.add(new SpikeModel(CourtModel.getCourtWidth()/2 - 1,1,CourtModel.getSpikeWidth(), CourtModel.getSpikeHeight()));
        }
    }
}
