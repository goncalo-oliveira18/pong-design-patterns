package Pong.state;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;

public abstract class State <T> {
    protected Controller<T> controller;
    public State(GUI gui, T model)
    {
        createController(model, gui);
    }
     public abstract void createController(T model, GUI gui);
    public void update(Game game){}
}
