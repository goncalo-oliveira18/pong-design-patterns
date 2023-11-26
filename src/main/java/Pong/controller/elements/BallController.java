package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;

import java.util.List;

public class BallController extends ElementController{
    List<BallModel> ballModelList;
    public BallController(CourtModel model, List<BallModel> ballModelList){
        super(model);
        this.ballModelList = ballModelList;
    }

    @Override
    public void execute(Game game, GUI gui) {
        moveBall();
    }
    @Override
    protected void setView(){
    }

    public void moveBall(){
        for(BallModel ball : ballModelList) {
            ball.move();
        }
    }
}
