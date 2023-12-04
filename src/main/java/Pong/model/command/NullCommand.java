package Pong.model.command;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;

import java.awt.*;
import java.io.IOException;

public class NullCommand extends Command{

    public NullCommand() {
    }

    @Override
    public String getText() {
        return "";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
    }
}
