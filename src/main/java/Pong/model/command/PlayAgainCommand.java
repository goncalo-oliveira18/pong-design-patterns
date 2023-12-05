package Pong.model.command;

import Pong.Game;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;

import java.awt.*;
import java.io.IOException;

public class PlayAgainCommand extends StartCommand{

    public PlayAgainCommand(Game game) {
        super(game);
    }

    @Override
    public String getText() {
        return "Play Again";
    }

}
