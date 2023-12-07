package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;

import java.awt.*;
import java.io.IOException;

public class LeftScoreCommand extends Command{
    private ScoreBoardModel scoreBoardModel;
    public LeftScoreCommand(ScoreBoardModel scoreBoardModel){
        this.scoreBoardModel = scoreBoardModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        scoreBoardModel.increaseScore1();
    }
}
