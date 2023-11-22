package Pong.state;

import Pong.Command;
import Pong.controller.MenuController;
import Pong.model.MenuModel;
import Pong.model.Model;

public class MenuState extends State<MenuModel>{
    public MenuState() { //Vai receber Gui do Game
        //super(gui);
    }
    @Override
    public MenuModel createModel() {
        return new MenuModel();
    }
    @Override
    public void createController(MenuModel model) {
        controller = new MenuController(model);
    }
    @Override
    public Command getCommand() {
        return null;
    }


}
