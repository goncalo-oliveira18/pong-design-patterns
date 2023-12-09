package Pong.model.command.menu;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.model.menu.InstructionModel;
import Pong.state.game.GameState;
import Pong.state.menu.InstructionState;

import java.awt.*;
import java.io.IOException;

public class MediumGameCommand extends MenuCommand{
    private Game game;
    public MediumGameCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.setEndingResult(5);
        game.changeTerminalProperty();
        game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
    }

    @Override
    public String getText() {
        return "Medium game: 5 points winner";
    }

}
