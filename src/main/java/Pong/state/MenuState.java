package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.MenuController;
import Pong.model.MenuModel;

public class MenuState extends State<MenuModel>{
    public MenuState(GUI gui, MenuModel model) { //Vai receber Gui do Game
        super(gui, model);
    }
    @Override
    public void createController(MenuModel model, GUI gui) {
        controller = new MenuController(model, gui);
    }


}
