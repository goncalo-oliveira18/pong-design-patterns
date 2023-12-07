package Pong.model.command.game;

import Pong.controller.game.PlayController;
import Pong.controller.game.elements.PowerBoxController;
import Pong.model.command.Command;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;

import java.awt.*;
import java.io.IOException;

public class LastPaddleTouchCommand extends Command{
    private PowerBoxController powerBoxController;
    private PaddleModel paddleModel;
    public LastPaddleTouchCommand(PowerBoxController powerBoxController, PaddleModel paddleModel){
        this.powerBoxController = powerBoxController;
        this.paddleModel = paddleModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        powerBoxController.setLastPaddle(paddleModel);
    }
}
