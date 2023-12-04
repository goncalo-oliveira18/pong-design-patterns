package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.MenuController;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.view.CourtView;
import Pong.view.MenuView;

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
