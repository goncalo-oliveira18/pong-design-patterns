package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.view.elements.BallView;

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
        view.draw(gui);
    }
    @Override
    protected void setView(){
        view = new BallView(model);
    }

    public void moveBall(){
        for(BallModel ball : ballModelList) {
            ball.setPosition(ball.move());
        }
    }
}
