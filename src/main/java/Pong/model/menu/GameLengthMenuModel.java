package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.*;

import java.util.Arrays;

public class GameLengthMenuModel extends MenuModel{
    public GameLengthMenuModel(Game game){
        super();
        this.options= Arrays.asList(new ShortGameCommand(game), new MediumGameCommand(game), new LongGameCommand(game));
        numOption = options.size();
    }

}
