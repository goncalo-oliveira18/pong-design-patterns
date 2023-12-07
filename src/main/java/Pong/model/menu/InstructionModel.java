package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.ReturnMenuCommand;

import java.util.Arrays;

public class InstructionModel extends MenuModel {
    public InstructionModel(Game game){
        super();
        currentOption = 0;
        this.options= Arrays.asList(new ReturnMenuCommand(game));
        numOption = options.size();
    }

}
