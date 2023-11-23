package Pong.view;

import Pong.GUI.GUI;
import Pong.model.MenuModel;
import Pong.model.Model;

public class MenuView extends View<MenuModel>{
    public MenuView(MenuModel menuModel, GUI gui){
        super(menuModel, gui);
    }
    @Override
    public void draw(){}
}
