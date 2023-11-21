package Pong.state;

import Pong.Command;
import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State {
    protected Model model;
    protected View view;
    protected Controller controller;
    public State(Model model){
        this.model=model;
        setView();
        setController();

    }
    public abstract void setView();
    public abstract void setController();
    public void update(){}
    public abstract Command getCommand();
}
