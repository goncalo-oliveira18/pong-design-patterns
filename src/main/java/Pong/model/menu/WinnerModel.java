package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.PlayAgainCommand;
import Pong.model.command.menu.ReturnMenuCommand;

import java.util.Arrays;

public class WinnerModel extends MenuModel {
    public WinnerModel(Game game){
        super();
        this.options= Arrays.asList(new PlayAgainCommand(game), new ReturnMenuCommand(game));
        numOption = options.size();
    }
}
