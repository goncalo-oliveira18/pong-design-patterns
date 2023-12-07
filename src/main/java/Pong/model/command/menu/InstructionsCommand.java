package Pong.model.command.menu;

import Pong.Game;
import Pong.model.menu.InstructionModel;
import Pong.state.menu.InstructionState;

import java.awt.*;
import java.io.IOException;

public class InstructionsCommand extends MenuCommand {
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
