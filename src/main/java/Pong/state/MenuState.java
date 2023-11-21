package Pong.state;

import Pong.Command;
import Pong.controller.MenuController;
import Pong.model.MenuModel;

public class MenuState extends State{
    public MenuState() { //Vai receber Gui do Game
        //super(gui);
    }

    @Override
    public void createController() {
        controller = new MenuController();
    }
    @Override
    public Command getCommand() {
        return null;
    }


}
