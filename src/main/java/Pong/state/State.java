package Pong.state;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;

public abstract class State <T> {
    //protected Gui gui
    protected Controller<T> controller;
    public State(GUI gui){ //vai receber Gui gui
        createController(createModel(), gui);
    }
    public abstract T createModel();
    public abstract void createController(T model, GUI gui);
    public void update(Game game){}
}
