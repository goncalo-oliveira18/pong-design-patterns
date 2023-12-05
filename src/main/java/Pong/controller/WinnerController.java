package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.MainMenuModel;
import Pong.model.WinnerModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.state.GameState;
import Pong.state.MenuState;

import java.awt.*;
import java.io.IOException;

public class WinnerController extends MenuController<WinnerModel> implements KeyObserver{
    public WinnerController(WinnerModel model) {
        super(model);
    }
}
