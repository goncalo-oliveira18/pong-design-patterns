package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.creator.factory.RandomCourtFactory;
import Pong.model.elements.PowerBoxModel;

import java.util.List;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private List<ElementController> elementControllerList;
    private RandomCourtFactory randomCourtFactory;
    public CourtController(CourtModel model, List<ElementController> elementControllerList) {
        super(model);
        randomCourtFactory = new RandomCourtFactory(model);
        this.elementControllerList = elementControllerList;
    }


    public void createRandomElements(){
        randomCourtFactory.createElements();
    }
    @Override
    public void execute(Game game, GUI gui) {
        for(ElementController controller : elementControllerList){
            controller.execute(game, gui);
        }
    }

}
