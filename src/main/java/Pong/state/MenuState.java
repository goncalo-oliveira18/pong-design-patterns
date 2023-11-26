package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.MenuController;
import Pong.model.MenuModel;

public class MenuState extends State<MenuModel>{
    public MenuState(MenuModel model) { //Vai receber Gui do Game
        super(model);
    }
    @Override
    public void createController(MenuModel model) {
        controller = new MenuController(model);
    }


}
