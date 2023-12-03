package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.model.CourtModel;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class PowerBoxController extends ElementController implements BallObserver {
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private List<PowerBoxBallModel> powerBoxesBallToRemove;
    private List<PowerBoxPaddleModel> powerBoxesPaddleToRemove;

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

    @Override
    public void onBallHitLeftSide() {

    }

    @Override
    public void onBallHitRightSide() {

    }

    @Override
    public void onBallHitPaddle() {

    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox) {
        powerBoxesBallToRemove.add(powerBox);
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {
        powerBoxesPaddleToRemove.add(powerBox);
    }
}
