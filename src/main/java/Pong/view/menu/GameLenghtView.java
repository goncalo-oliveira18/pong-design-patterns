package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.elements.Position;
import Pong.model.menu.GameLengthMenuModel;
import Pong.model.menu.MainMenuModel;
import Pong.view.View;

public class GameLenghtView extends View<GameLengthMenuModel> {
        public GameLenghtView(GameLengthMenuModel model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 4, 2), "PONG", "#FF0000");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 + 1 , 2), "GAME", "#0000FF");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 13, 5), "$","#FFEA00");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 - 12 , 5), "choose the game's length", "#FFFFFF");
        gui.drawText(new Position(Game.DEFAULT_TERMINAL_SIZE.getColumns() / 2 + 12, 5), "$","#FFEA00");
        for (int i=0;i<model.getNumOptions();i++){
            gui.drawText(new Position(1,10+i * 2),model.getOption(i).getText(), i== model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
            if(i == model.getCurrentOption()) gui.drawText(new Position(0,10+i * 2), "~", "#9fd12d");
        }

    }
}
