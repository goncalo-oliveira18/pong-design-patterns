package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static Pong.Game.logger;
import static java.util.logging.Level.INFO;

public class PowerBoxController extends CmdControlledElement{
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private List<PowerBoxBallModel> powerBoxesBallToRemove;
    private List<PowerBoxPaddleModel> powerBoxesPaddleToRemove;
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
        while(!commandList.isEmpty()){
            try {
                commandList.get(0).execute();
            } catch (IOException | FontFormatException e) {
                logger.log(INFO, "something has gone terribly wrong", e);
            }
            commandList.remove(0);
        }
        for(PowerBoxBallModel powerBoxToRemove : powerBoxesBallToRemove){
            powerBoxBallList.remove(powerBoxToRemove);
        }
        for(PowerBoxPaddleModel powerBoxToRemove : powerBoxesPaddleToRemove){
            powerBoxPaddleList.remove(powerBoxToRemove);
        }
    }

}
