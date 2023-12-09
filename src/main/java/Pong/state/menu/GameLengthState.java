package Pong.state.menu;

import Pong.GUI.GUI;
import Pong.controller.menu.GameLengthMenuController;
import Pong.controller.menu.MainMenuController;
import Pong.model.menu.GameLengthMenuModel;
import Pong.model.menu.MainMenuModel;
import Pong.state.State;
import Pong.view.menu.GameLenghtView;
import Pong.view.menu.MenuView;

public class GameLengthState extends State<GameLengthMenuModel> {
    public GameLengthState(GameLengthMenuModel model, GUI gui) { //Vai receber Gui do Game
        super(model, gui);
    }
    @Override
    public void createController(GameLengthMenuModel model) {
        GameLengthMenuController tmp = new GameLengthMenuController(model);
        controller = tmp;
        gui.clear();
        gui.addObserver(tmp);
    }

    @Override
    public void createView(GameLengthMenuModel model) {
        view = new GameLenghtView(model);
    }
}
