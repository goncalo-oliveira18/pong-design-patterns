package Pong.state.menu;

import Pong.GUI.GUI;
import Pong.controller.menu.GameLengthMenuController;
import Pong.model.menu.GameLengthMenuModel;
import Pong.state.State;
import Pong.view.menu.GameLengthView;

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
        view = new GameLengthView(model);
    }
}
