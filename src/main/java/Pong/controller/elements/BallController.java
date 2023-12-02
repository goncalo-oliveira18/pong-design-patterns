package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.model.CourtModel;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxModel;
import Pong.view.elements.BallView;

import java.util.ArrayList;
import java.util.List;

public class BallController extends ElementController{
    List<BallModel> ballModelList;
    List<BallObserver> ballObservers;
    PaddleModel lastPaddle;
    public BallController(CourtModel model, List<BallModel> ballModelList){
        super(model);
        this.ballModelList = ballModelList;
        ballObservers = new ArrayList<>();
    }
    public void addBallObserver(BallObserver ballObserver){
        ballObservers.add(ballObserver);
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
                    lastPaddle = paddle;
                    ball.setXDirection(-ball.getXDirection());
                    for(BallObserver ballObserver: ballObservers){
                        ballObserver.onBallHitPaddle();
                    }
                }
            }
            for (PowerBoxModel powerBox : model.getPowerBoxes()){
                if(ball.collision(powerBox)){
                    powerBox.applyPower(ball);
                    for(BallObserver ballObserver: ballObservers){
                        ballObserver.onBallHitPowerBox(powerBox);
                    }
                }
            }
            if (ball.getPosition().getX()<=0){
                for(BallObserver ballObserver: ballObservers){
                    ballObserver.onBallHitLeftSide();
                }

            }
            if (ball.getPosition().getX()>=CourtModel.getCourtWidth()-ball.getWidth()){
                for(BallObserver ballObserver: ballObservers){
                    ballObserver.onBallHitRightSide();
                }
            }

        }
    }
}
