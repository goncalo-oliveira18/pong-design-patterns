package Pong.controller;

import Pong.GUI.GUI;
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
    public Controller(T model, GUI gui){
        this.model = model;
        setView(gui);
    }
    protected T getModel(){return model;}
    protected abstract void setView(GUI gui);
    protected abstract void processKey(Game game);
    public abstract void execute(Game game);
    protected void draw(){
        view.draw();
    }
}
