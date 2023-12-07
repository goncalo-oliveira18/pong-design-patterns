package Pong.model.command.menu;

import Pong.Game;
import Pong.model.menu.WinnerModel;
import Pong.state.menu.WinnerState;

import java.awt.*;
import java.io.IOException;

public class WinnerCommand extends MenuCommand {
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
