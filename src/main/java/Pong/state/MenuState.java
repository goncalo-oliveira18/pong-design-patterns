package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.menu.MenuController;
import Pong.model.menu.MenuModel;
import Pong.view.menu.MenuView;

public class MenuState extends State<MenuModel>{
    public MenuState(MenuModel model, GUI gui) { //Vai receber Gui do Game
        super(model, gui);
    }
    @Override
    public void createController(MenuModel model) {
        MenuController tmp = new MenuController(model);
        controller = tmp;
        gui.clear();
        gui.addObserver(tmp);
    }

    @Override
    public void createView(MenuModel model) {
        view = new MenuView(model);
    }
}
