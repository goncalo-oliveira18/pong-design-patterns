package Pong.model.command.menu;

import Pong.Game;

public class PlayAgainCommand extends StartCommand{

    public PlayAgainCommand(Game game) {
        super(game);
    }

    @Override
    public String getText() {
        return "Play Again";
    }

}
