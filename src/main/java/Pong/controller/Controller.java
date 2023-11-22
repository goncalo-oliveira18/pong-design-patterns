package Pong.controller;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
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
    protected abstract void processKey(Game game);
    protected void draw() {
        //view.draw();
    }
    public abstract void execute(Game game);
}
