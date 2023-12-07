package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.elements.BallModel;

import java.awt.*;
import java.io.IOException;

public class InvertBallDirCommand extends Command {
    private BallModel ballModel;
    public InvertBallDirCommand(BallModel ballModel){
        this.ballModel = ballModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        ballModel.setXDirection(-ballModel.getXDirection());
    }
}
