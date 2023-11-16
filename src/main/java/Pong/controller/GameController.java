package Pong.controller;

import Pong.model.GameModel;
import Pong.view.GameView;

public class GameController {
    private GameModel model;
    private GameView view;

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
    }

    public void startGame(){}
}
