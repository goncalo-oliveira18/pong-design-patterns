package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.view.View;

public abstract class Controller <T> {
    protected T model;

    public Controller(T model){
        this.model = model;
    }
    protected T getModel(){return model;}

    public abstract void execute(Game game, GUI gui);

}
