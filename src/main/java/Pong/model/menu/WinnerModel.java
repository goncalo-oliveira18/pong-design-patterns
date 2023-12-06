package Pong.model.menu;

import Pong.Game;
import Pong.model.menu.MenuModel;
import Pong.model.command.PlayAgainCommand;
import Pong.model.command.ReturnMenuCommand;

import java.util.Arrays;
import java.util.List;

public class WinnerModel extends MenuModel {
    public WinnerModel(Game game){
        super();
        this.options= Arrays.asList(new PlayAgainCommand(game), new ReturnMenuCommand(game));
        numOption = options.size();
    }
}
