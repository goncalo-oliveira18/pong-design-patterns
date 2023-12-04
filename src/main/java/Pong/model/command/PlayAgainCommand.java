package Pong.model.command;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;

import java.awt.*;
import java.io.IOException;

public class PlayAgainCommand extends Command{
    private Game game;

    public PlayAgainCommand(Game game) {
        this.game = game;
    }

    @Override
    public String getText() {
        return "Play Again";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.changeTerminalProperty();
        game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
    }
}
