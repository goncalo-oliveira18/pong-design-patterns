package Pong.controller.elements;

import Pong.Game;
import Pong.model.Model;
import Pong.view.elements.BallView;
import Pong.view.elements.PaddleView;

public class PaddleController extends ElementController{
    PaddleController(Model model){
        super(model);
    }
    @Override
    protected void setView(){
        view = new PaddleView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status
}
}
