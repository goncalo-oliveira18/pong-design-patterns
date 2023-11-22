package Pong.state;

import Pong.Command;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State <T> {
    //protected Gui gui
    protected Controller<T> controller;
    public State(){ //vai receber Gui gui
        createController(createModel());
    }
    public abstract T createModel();
    public abstract void createController(T model);
    public void update(Game game){}
    public abstract Command getCommand();
}
