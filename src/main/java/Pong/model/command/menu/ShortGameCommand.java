package Pong.model.command.menu;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.model.menu.InstructionModel;
import Pong.state.game.GameState;
import Pong.state.menu.InstructionState;

import java.awt.*;
import java.io.IOException;

public class ShortGameCommand extends MenuCommand{
    private Game game;
    public ShortGameCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.setEndingResult(3);
        game.changeTerminalProperty();
        game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
    }

    @Override
    public String getText() {
        return "Short game: 3 points winner";
    }
}
