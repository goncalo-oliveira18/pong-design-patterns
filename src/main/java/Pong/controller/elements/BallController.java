package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;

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
            for (PowerBoxBallModel powerBox : model.getPowerBoxesBall()){
                if(ball.collision(powerBox)){
                    powerBox.applyPower(ball);
                    for(BallObserver ballObserver: ballObservers){
                        ballObserver.onBallHitPowerBoxBall(powerBox);
                    }
                }
            }
            for (PowerBoxPaddleModel powerBox : model.getPowerBoxesPaddle()){
                if(ball.collision(powerBox)){
                    powerBox.applyPower(lastPaddle);
                    for(BallObserver ballObserver: ballObservers){
                        ballObserver.onBallHitPowerBoxPaddle(powerBox);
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
