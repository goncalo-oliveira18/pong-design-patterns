package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PowerBoxModel;
import Pong.view.elements.BallView;

import java.util.List;

public class BallController extends ElementController{
    List<BallModel> ballModelList;
    public BallController(CourtModel model, GUI gui, List<BallModel> ballModelList){
        super(model, gui);
        this.ballModelList = ballModelList;
    }

    @Override
    public void execute(Game game) {
        moveBall();
    }
    @Override
    protected void setView(GUI gui){
    }

    public void moveBall(){
        for(BallModel ball : ballModelList) {
            ball.move();
        }
    }
}
