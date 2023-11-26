package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.view.View;

public abstract class Controller <T> {
    protected T model;
    protected View<T> view;
    public Controller(T model){
        this.model = model;
        setView();
    }
    protected T getModel(){return model;}
    protected abstract void setView();

    public abstract void execute(Game game, GUI gui);

}
