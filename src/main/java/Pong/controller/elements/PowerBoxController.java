package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.model.CourtModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxBallModel;

import java.util.ArrayList;
import java.util.List;

public class PowerBoxController extends ElementController implements BallObserver {
    private List<PowerBoxBallModel> powerBoxModelList;
    private List<PowerBoxBallModel> powerBoxesToRemove;

    public PowerBoxController(CourtModel model, List<PowerBoxBallModel> powerBoxModelList) {
        super(model);
        this.powerBoxModelList = powerBoxModelList;
        powerBoxesToRemove = new ArrayList<>();
    }


    @Override
    public void execute(Game game, GUI gui) {
        for(PowerBoxBallModel powerBoxToRemove : powerBoxesToRemove){
            powerBoxModelList.remove(powerBoxToRemove);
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
    public void onBallHitPowerBox(PowerBoxBallModel powerBox, PaddleModel paddle) {
        powerBoxesToRemove.add(powerBox);
    }
}
