package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.command.Command;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.command.menu.MenuCommand;
import Pong.model.command.menu.WinnerCommand;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import static Pong.Game.logger;
import static java.util.logging.Level.INFO;

public class ScoreBoardController extends CmdControlled<ScoreBoardModel>{
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
    }

    @Override
    public void execute(Game game, GUI gui) {
        executeCommands();
        if (model.getScore1()== game.getEndingResult() || model.getScore2() == game.getEndingResult()) {
            int winner = model.getScore1() == game.getEndingResult() ? 1 : 2;
            MenuCommand winnerCommand = new WinnerCommand(game, winner);
            try {
                winnerCommand.execute();
            } catch (IOException | FontFormatException e) {
                logger.log(INFO, "something has gone terribly wrong", e);
            }
        }
    }
}
