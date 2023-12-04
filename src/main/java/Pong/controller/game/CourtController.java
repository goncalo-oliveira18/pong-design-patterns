package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.game.elements.ElementController;
import Pong.model.game.CourtModel;
import Pong.model.creator.factory.CourtRandomFactory;

import java.util.List;

public class CourtController extends Controller<CourtModel> {
    //private Gui gui;
    private List<ElementController> elementControllerList;
    private CourtRandomFactory randomCourtFactory;
    public CourtController(CourtModel model, List<ElementController> elementControllerList) {
        super(model);
        randomCourtFactory = new CourtRandomFactory(model);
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
