package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.AutoYMovableModel;
import Pong.model.game.elements.SpikeModel;

import java.util.List;

public class SpikeController extends ElementController implements AutoYMovableController<SpikeModel> {
    List<SpikeModel> spikeModelList;
    public SpikeController(CourtModel model, List<SpikeModel> spikeModelList) {
        super(model);
        this.spikeModelList = spikeModelList;
    }

    @Override
    public void move(){
        for(SpikeModel spike : spikeModelList) {
            checkYColisions(spike);
            spike.setPosition(spike.move());
        }
    }

    @Override
    public void checkYColisions(SpikeModel spike) {
        if (spike.getPosition().getY()<=0){
            spike.setYDirection(-spike.getYDirection());
        }
        if (spike.getPosition().getY()>= CourtModel.getCourtHeight()-spike.getHeight()){
            spike.setYDirection(-spike.getYDirection());
        }
    }


    @Override
    public void execute(Game game, GUI gui) {
        move();
    }
}
