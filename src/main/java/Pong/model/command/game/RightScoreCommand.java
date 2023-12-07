package Pong.model.command.game;

import Pong.model.command.Command;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;

import java.awt.*;
import java.io.IOException;

public class RightScoreCommand extends Command{
    private ScoreBoardModel scoreBoardModel;
    public RightScoreCommand(ScoreBoardModel scoreBoardModel){
        this.scoreBoardModel = scoreBoardModel;
    }
    @Override
    public void execute() throws IOException, FontFormatException {
        scoreBoardModel.increaseScore2();
    }
}
