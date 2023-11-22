package Pong.controller;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
import Pong.view.View;

public abstract class Controller {
    protected Model model;
    protected View view;
    public Controller(Model model){
        this.model = model;
        setView();
    }
    protected Model getModel(){return model;}
    protected abstract void setView();
    protected abstract void processKey(Game game);
    protected void draw() {
        //view.draw();
    }
    public void upgrade(Game game){
        processKey(game);
        draw();
    }
}
