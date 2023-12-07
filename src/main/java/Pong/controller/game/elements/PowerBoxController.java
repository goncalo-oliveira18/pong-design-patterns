package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.game.CollisionObserver;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class PowerBoxController extends ElementController implements CollisionObserver {
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private List<PowerBoxBallModel> powerBoxesBallToRemove;
    private List<PowerBoxPaddleModel> powerBoxesPaddleToRemove;
    private PaddleModel lastPaddle;
    public PowerBoxController(CourtModel model, List<PowerBoxBallModel> powerBoxModelList, List<PowerBoxPaddleModel> powerBoxPaddleList) {
        super(model);
        this.powerBoxBallList = powerBoxModelList;
        this.powerBoxPaddleList = powerBoxPaddleList;
        powerBoxesBallToRemove = new ArrayList<>();
        powerBoxesPaddleToRemove = new ArrayList<>();
    }


    @Override
    public void execute(Game game, GUI gui) {
        for(PowerBoxBallModel powerBoxToRemove : powerBoxesBallToRemove){
            powerBoxBallList.remove(powerBoxToRemove);
        }
        for(PowerBoxPaddleModel powerBoxToRemove : powerBoxesPaddleToRemove){
            powerBoxPaddleList.remove(powerBoxToRemove);
        }
    }

    public void setLastPaddle(PaddleModel lastPaddle){this.lastPaddle = lastPaddle;}
    @Override
    public void onBallHitLeftSide() {
    }
    @Override
    public void onBallHitRightSide() {
    }
    @Override
    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
        lastPaddle = paddle;
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {
        powerBox.applyPower(ball);
        powerBoxesBallToRemove.add(powerBox);
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {
        powerBox.applyPower(lastPaddle);
        powerBoxesPaddleToRemove.add(powerBox);
    }

}
