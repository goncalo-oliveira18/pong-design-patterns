package Pong.model.command;

import Pong.Game;
import Pong.model.WinnerModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.WinnerState;

import java.awt.*;
import java.io.IOException;

public class WinnerCommand extends Command{
    private Game game;
    private int winner;
    public WinnerCommand(Game game, int winner) {
        this.winner = winner;
        this.game = game;
    }

    @Override
    public String getText() {
        return "";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
        game.setState(new WinnerState(new WinnerModel(game), game.getGUI(),winner));
    }
}
