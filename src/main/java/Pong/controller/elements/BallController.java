package Pong.controller.elements;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.elements.BallView;

public class BallController extends ElementController{
    BallController(Model model){
        super(model);
    }
    @Override
    protected void setView(){
        view = new BallView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status
}
