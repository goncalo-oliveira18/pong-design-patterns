package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.elements.PowerBoxModel;
import Pong.view.elements.PowerBoxView;

import java.util.List;

public class PowerBoxController extends ElementController{
    private List<PowerBoxModel> powerBoxModelList;

    public PowerBoxController(CourtModel model, GUI gui, List<PowerBoxModel> powerBoxModelList) {
        super(model, gui);
        this.powerBoxModelList = powerBoxModelList;
    }


    @Override
    protected void setView(GUI gui){
    }

    @Override
    public void execute(Game game) {

    }
}
