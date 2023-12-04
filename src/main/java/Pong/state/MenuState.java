package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.MenuController;
import Pong.model.MainMenuModel;
import Pong.view.menu.MenuView;

public class MenuState extends State<MainMenuModel>{
    public MenuState(MainMenuModel model, GUI gui) { //Vai receber Gui do Game
        super(model, gui);
    }
    @Override
    public void createController(MainMenuModel model) {
        MenuController tmp = new MenuController(model);
        controller = tmp;
        gui.clear();
        gui.addObserver(tmp);
    }

    @Override
    public void createView(MainMenuModel model) {
        view = new MenuView(model);
    }
}
