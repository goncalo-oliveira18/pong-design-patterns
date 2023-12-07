package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.ExitCommand;
import Pong.model.command.menu.InstructionsCommand;
import Pong.model.command.menu.StartCommand;

import java.util.Arrays;

public class MainMenuModel extends MenuModel {
    public MainMenuModel(Game game){
        super();
        this.options= Arrays.asList(new StartCommand(game), new InstructionsCommand(game), new ExitCommand(game));
        numOption = options.size();
    }
    public boolean selectedInstructions(){return currentOption==1;}
}
