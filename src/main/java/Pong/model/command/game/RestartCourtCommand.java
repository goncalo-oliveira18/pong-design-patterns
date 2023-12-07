package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.CourtModel;
import Pong.model.game.PlayModel;
import Pong.model.game.elements.BallModel;

import java.awt.*;
import java.io.IOException;

public class RestartCourtCommand extends Command {
    private PlayModel playModel;
    public RestartCourtCommand(PlayModel playModel){
        this.playModel = playModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        playModel.restartCourtModel();
    }
}

