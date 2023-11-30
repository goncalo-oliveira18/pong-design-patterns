package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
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
    }

    public void moveBall(){
        for(BallModel ball : ballModelList) {
            checkBallColisions();
            ball.setPosition(ball.move());
        }
    }
    public void checkBallColisions(){
        for (BallModel ball:ballModelList){
            if (ball.getPosition().getY()<=0){
                ball.setYDirection(-ball.getYDirection());
            }
            if (ball.getPosition().getY()>= CourtModel.getCourtHeight()-ball.getHeight()){
                ball.setYDirection(-ball.getYDirection());
            }
            for (PaddleModel paddle : model.getPaddles()){
                if(ball.collision(paddle)){
                    ball.setXDirection(-ball.getXDirection());
                }
            }
            if (ball.getPosition().getX()<=0){
                model.getScoreBoardModel().increaseScore2();
                model.setCourtFactory(new DefaultCourtFactory(model));
            }
            if (ball.getPosition().getX()>=CourtModel.getCourtWidth()-ball.getWidth()){
                model.getScoreBoardModel().increaseScore1();
                model.setCourtFactory(new DefaultCourtFactory(model));
            }

        }
    }
}
