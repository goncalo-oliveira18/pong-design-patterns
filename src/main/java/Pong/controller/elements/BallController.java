package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.view.elements.BallView;

public class BallController extends ElementController{
    public BallController(CourtModel model, GUI gui){
        super(model, gui);
    }

    @Override
    public void execute(Game game) {
        moveBall();
    }
    @Override
    protected void setView(GUI gui){
        view = new BallView(getModel(), gui); //vai passar Gui
    }

    public void moveBall(){
        model.getBalls().move();
    }
}
