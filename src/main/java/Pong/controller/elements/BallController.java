package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.elements.BallView;

public class BallController extends ElementController{
    public BallController(CourtModel model, GUI gui){
        super(model, gui);
    }

    @Override
    public void execute(Game game) {

    }
    @Override
    public void setView(GUI gui){
        view = new BallView(getModel(), gui); //vai passar Gui
    }
    @Override
    public void processKey(Game game){} //will invoke CourtModel, needs game to change game status
    public void moveBall(){
        model.getBall().move();
    }
}
