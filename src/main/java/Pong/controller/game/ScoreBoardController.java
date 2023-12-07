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

public class ScoreBoardController extends Controller<ScoreBoardModel> implements CmdControlledInterface{
    protected List<Command> commandList;
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
        commandList = new ArrayList<>();
    }

    @Override
    public void execute(Game game, GUI gui) {
        executeCommands();
        if (model.getScore1()== Game.ENDING_RESULT || model.getScore2() == Game.ENDING_RESULT) {
            int winner = model.getScore1() == Game.ENDING_RESULT ? 1 : 2;
            MenuCommand winnerCommand = new WinnerCommand(game, winner);
            try {
                winnerCommand.execute();
            } catch (IOException e) {
            } catch (FontFormatException e) {
            }
        }
    }



    @Override
    public void executeCommands() {
        System.out.println(commandList.size());
        while(!commandList.isEmpty()){
            System.out.println("removing...");
            try {
                commandList.get(0).execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (FontFormatException e) {
                throw new RuntimeException(e);
            }
            commandList.remove(0);
        }
    }

    @Override
    public void addCommand(Command command) {
        commandList.add(command);
      //  System.out.println(commandList.size());
    }
}
