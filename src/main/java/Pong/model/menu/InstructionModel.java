package Pong.model.menu;

import Pong.Game;
import Pong.model.menu.MenuModel;
import Pong.model.command.ReturnMenuCommand;

import java.util.Arrays;
import java.util.List;

public class InstructionModel extends MenuModel {
    public InstructionModel(Game game){
        super();
        currentOption = 0;
        this.options= Arrays.asList(new ReturnMenuCommand(game));
        numOption = options.size();
    }

}
