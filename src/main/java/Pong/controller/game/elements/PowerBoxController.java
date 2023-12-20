package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class PowerBoxController extends CmdControlledElement{
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    List<PowerBoxBallModel> powerBoxesBallToRemove;
    List<PowerBoxPaddleModel> powerBoxesPaddleToRemove;
    public PowerBoxController(CourtModel model) {
        super(model);
        this.powerBoxBallList = model.getPowerBoxesBall();
        this.powerBoxPaddleList = model.getPowerBoxesPaddle();
        powerBoxesBallToRemove = new ArrayList<>();
        powerBoxesPaddleToRemove = new ArrayList<>();
    }
    public void addPowerBoxBallRemoval(PowerBoxBallModel powerBoxBallModel){
        powerBoxesBallToRemove.add(powerBoxBallModel);
    }
    public void addPowerBoxPaddleRemoval(PowerBoxPaddleModel powerBoxPaddleModel){
        powerBoxesPaddleToRemove.add(powerBoxPaddleModel);
    }

    @Override
    public void execute(Game game, GUI gui) {
        executeCommands();
        for(PowerBoxBallModel powerBoxToRemove : powerBoxesBallToRemove){
            powerBoxBallList.remove(powerBoxToRemove);
        }
        powerBoxesBallToRemove.clear();
        for(PowerBoxPaddleModel powerBoxToRemove : powerBoxesPaddleToRemove){
            powerBoxPaddleList.remove(powerBoxToRemove);
        }
        powerBoxesPaddleToRemove.clear();
    }

}
