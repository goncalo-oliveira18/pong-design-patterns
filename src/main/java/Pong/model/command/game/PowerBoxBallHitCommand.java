package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.PowerBoxBallModel;

import java.awt.*;
import java.io.IOException;

public class PowerBoxBallHitCommand extends Command {
    private PowerBoxBallModel powerBoxModel;
    private BallModel ballModel;
    public PowerBoxBallHitCommand(PowerBoxBallModel powerBoxModel, BallModel ballModel){
        this.powerBoxModel = powerBoxModel;
        this.ballModel = ballModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        powerBoxModel.applyPower(ballModel);

    }
}
