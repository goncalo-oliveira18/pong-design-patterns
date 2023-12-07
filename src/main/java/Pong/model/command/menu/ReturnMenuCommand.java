package Pong.model.command.menu;

import Pong.Game;
import Pong.model.menu.MainMenuModel;
import Pong.state.menu.MenuState;

import java.awt.*;
import java.io.IOException;

public class ReturnMenuCommand extends MenuCommand {
    private Game game;

    public ReturnMenuCommand(Game game) {
        this.game = game;
    }

    @Override
    public String getText() {
        return "Return to Menu";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE, Game.DEFAULT_FONT_SIZE);
        game.setState(new MenuState(new MainMenuModel(game), game.getGUI()));
    }
}
