package Pong.model.command;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;

import java.awt.*;
import java.io.IOException;

public class ExitCommand extends Command{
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
