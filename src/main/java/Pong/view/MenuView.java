package Pong.view;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

import java.util.Random;

public class MenuView extends View<MenuModel>{
    public MenuView(MenuModel menuModel){
        super(menuModel);
    }
    @Override
    public void drawElements(GUI gui) {
        /*
        MyRandom random = new MyRandom();
        int numBalls = 5;
        for (int i = 0; i < numBalls; i++) {
            int x = random.nextInt(0, Game.DEFAULT_TERMINAL_SIZE.getColumns());
            int y = random.nextInt(0, Game.DEFAULT_TERMINAL_SIZE.getRows());
            gui.drawText(new Position(x, y), "~", "#00FF00");
        }
*/
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 4, 2), "PONG", "#FF0000");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 + 1 , 2), "GAME", "#0000FF");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 2 , 4), "Menu", "#FFFFFF");
        for (int i=0;i<model.getNumOptions();i++){
            gui.drawText(new Position(5,9+i * 2),model.getOption(i), i== model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
            if(i == model.getCurrentOption()) gui.drawText(new Position(4,9+i * 2), "~", "#9fd12d");
        }

    }
}
