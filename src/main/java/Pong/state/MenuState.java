package Pong.state;

import Pong.Command;
import Pong.GUI.GUI;
import Pong.controller.MenuController;
import Pong.model.MenuModel;
import Pong.model.Model;

public class MenuState extends State<MenuModel>{
    public MenuState(GUI gui) { //Vai receber Gui do Game
        super(gui);
    }
    @Override
    public MenuModel createModel() {
        return new MenuModel();
    }
    @Override
    public void createController(MenuModel model, GUI gui) {
        controller = new MenuController(model, gui);
    }
    @Override
    public Command getCommand() {
        return null;
    }


}
