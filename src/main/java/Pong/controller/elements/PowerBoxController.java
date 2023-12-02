package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.model.CourtModel;
import Pong.model.creator.elements.PowerBoxCreator;
import Pong.model.creator.factory.RandomCourtFactory;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class PowerBoxController extends ElementController implements BallObserver {
    private List<PowerBoxModel> powerBoxModelList;
    private List<PowerBoxModel> powerBoxesToRemove;

    public PowerBoxController(CourtModel model, List<PowerBoxModel> powerBoxModelList) {
        super(model);
        this.powerBoxModelList = powerBoxModelList;
        powerBoxesToRemove = new ArrayList<>();
    }


    @Override
    public void execute(Game game, GUI gui) {
        for(PowerBoxModel powerBoxToRemove : powerBoxesToRemove){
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
    public void onBallHitPowerBox(PowerBoxModel powerBox) {
        powerBoxesToRemove.add(powerBox);
    }
}
