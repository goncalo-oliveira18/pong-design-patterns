package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.awt.*;
import java.io.IOException;

public class PowerBoxPaddleHitCommand extends Command {
    private PowerBoxPaddleModel powerBoxModel;
    private PaddleModel paddleModel;
    public PowerBoxPaddleHitCommand(PowerBoxPaddleModel powerBoxModel, PaddleModel paddleModel){
        this.powerBoxModel = powerBoxModel;
        this.paddleModel = paddleModel;

    }
    @Override
    public void execute() throws IOException, FontFormatException {
        powerBoxModel.applyPower(paddleModel);
    }
}
