package Pong.model.command.game;

import Pong.controller.game.PlayController;
import Pong.model.command.Command;
import Pong.model.game.elements.BallModel;

import java.awt.*;
import java.io.IOException;

public class CreatePowerBoxCommand extends Command {
    private PlayController playController;
    public CreatePowerBoxCommand(PlayController playController){
        this.playController = playController;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        playController.getCourtController().createRandomElements();
    }
}
