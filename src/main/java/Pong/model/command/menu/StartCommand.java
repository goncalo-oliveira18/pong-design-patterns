package Pong.model.command.menu;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.model.menu.GameLengthMenuModel;
import Pong.model.menu.InstructionModel;
import Pong.state.game.GameState;
import Pong.state.menu.GameLengthState;
import Pong.state.menu.InstructionState;
import Pong.state.menu.MenuState;

import java.awt.*;
import java.io.IOException;

public class StartCommand extends MenuCommand {
    private Game game;

    public StartCommand(Game game) {
        this.game = game;
    }

    @Override
    public String getText() {
        return "Start";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        //game.changeTerminalProperty();
      //  game.setState(new GameState(new PlayFactory().createModel(), game.getGUI()));
        game.setState(new GameLengthState(new GameLengthMenuModel(game), game.getGUI()));
    }
}
