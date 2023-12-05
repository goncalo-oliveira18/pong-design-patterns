package Pong.controller.menu;

import Pong.controller.KeyObserver;
import Pong.controller.menu.MenuController;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MainMenuModel;

public class MainMenuController extends MenuController<MainMenuModel> implements KeyObserver {
    public MainMenuController(MainMenuModel model) {
        super(model);
    }
}