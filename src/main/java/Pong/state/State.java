package Pong.state;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;

public abstract class State <T> {
    protected Controller<T> controller;
    public State(T model)
    {
        createController(model);
    }
     public abstract void createController(T model);
    public void update(Game game, GUI gui){
        controller.execute(game, gui);
    }
}
