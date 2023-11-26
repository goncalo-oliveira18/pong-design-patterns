package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.elements.PowerBoxModel;

import java.util.List;

public class PowerBoxController extends ElementController{
    private List<PowerBoxModel> powerBoxModelList;

    public PowerBoxController(CourtModel model, List<PowerBoxModel> powerBoxModelList) {
        super(model);
        this.powerBoxModelList = powerBoxModelList;
    }


    @Override
    protected void setView(){
    }

    @Override
    public void execute(Game game, GUI gui) {

    }
}
