package Pong.model.command;

import Pong.Game;
import Pong.model.InstructionModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.InstructionState;

import java.awt.*;
import java.io.IOException;

public class InstructionsCommand extends Command{
    private Game game;
    public InstructionsCommand(Game game) {
        this.game = game;
    }

    @Override
    public String getText() {
        return "Instructions";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
        game.changeTerminalProperty();
        game.setState(new InstructionState(new InstructionModel(game), game.getGUI()));
    }
}
