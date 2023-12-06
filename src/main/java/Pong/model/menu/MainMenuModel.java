package Pong.model.menu;

import Pong.Game;
import Pong.model.menu.MenuModel;
import Pong.model.command.ExitCommand;
import Pong.model.command.InstructionsCommand;
import Pong.model.command.StartCommand;

import java.util.Arrays;
import java.util.List;

public class MainMenuModel extends MenuModel {
    public MainMenuModel(Game game){
        super();
        this.options= Arrays.asList(new StartCommand(game), new InstructionsCommand(game), new ExitCommand(game));
        numOption = options.size();
    }
    public boolean selectedInstructions(){return currentOption==1;}
}
