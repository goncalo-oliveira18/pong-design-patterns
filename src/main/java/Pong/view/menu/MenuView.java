package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.menu.MainMenuModel;
import Pong.model.game.elements.Position;
import Pong.view.View;

public class MenuView extends View<MainMenuModel> {
    public MenuView(MainMenuModel menuModel){
        super(menuModel);
    }
    @Override
    public void drawElements(GUI gui) {

        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 4, 2), "PONG", "#FF0000");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 + 1 , 2), "GAME", "#0000FF");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 2 , 4), "Menu", "#FFFFFF");


        for (int i=0;i<model.getNumOptions();i++){
            gui.drawText(new Position(5,9+i * 2),model.getOption(i).getText(), i== model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
            if(i == model.getCurrentOption()) gui.drawText(new Position(4,9+i * 2), "~", "#9fd12d");
        }

    }
}
