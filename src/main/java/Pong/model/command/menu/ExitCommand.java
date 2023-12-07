package Pong.model.command.menu;

import Pong.Game;

import java.awt.*;
import java.io.IOException;

public class ExitCommand extends MenuCommand {
    private Game game;
    public ExitCommand(Game game) {
        this.game = game;
    }

    @Override
    public String getText() {
        return "Exit";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.setState(null);
    }
}
