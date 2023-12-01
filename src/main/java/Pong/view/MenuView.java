package Pong.view;

import Pong.GUI.GUI;
import Pong.model.MenuModel;
import Pong.model.Position;

public class MenuView extends View<MenuModel>{
    public MenuView(MenuModel menuModel){
        super(menuModel);
    }
    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(5, 5), "Menu", "#FFFFFF");
        for (int i=0;i<model.getNumOptions();i++){
            gui.drawText(new Position(5,7+i),model.getOption(i), i== model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
        }
    }
}
