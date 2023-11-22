package Pong.controller;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
import Pong.view.View;

public abstract class Controller {
    private Model model;
    private View view;
    public Controller(){
        model = createModel();
        view = createView();
    }
    protected Model getModel(){return model;}
    protected abstract Model createModel();
    protected abstract View createView();
    protected abstract void processKey(Game game);
    protected void draw() {
        //view.draw();
    }
    public void upgrade(Game game){
        processKey(game);
        draw();
    }
}
