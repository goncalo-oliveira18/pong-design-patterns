package Pong.state;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.view.View;

public abstract class State <T> {
    protected Controller<T> controller;
    protected View<T> view;
    protected GUI gui;
    public State(T model, GUI gui)
    {
        this.gui = gui;
        createController(model);
        createView(model);
    }
     public abstract void createController(T model);
    public abstract void createView(T model);
    public void update(Game game, GUI gui){
        controller.execute(game, gui);
        view.drawElements(gui);
    }
}
