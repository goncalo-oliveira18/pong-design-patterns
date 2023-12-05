package Pong.controller.menu;

import Pong.controller.KeyObserver;
import Pong.controller.menu.MenuController;
import Pong.model.menu.WinnerModel;

public class WinnerController extends MenuController<WinnerModel> implements KeyObserver {
    public WinnerController(WinnerModel model) {
        super(model);
    }
}
