package Pong.state;

import Pong.Command;
import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State {
    //protected Gui gui
    protected Controller controller;
    public State(){ //vai receber Gui gui
        createController();
    }
    public abstract void createController();
    public void update(){}
    public abstract Command getCommand();
}
