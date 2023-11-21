package Pong.state;

import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State {
    private Model model;
    private View view;
    private Controller controller;
    public State(Model model){
        this.model=model;
        setView();
        setController();

    }
    public abstract void setView();
    public abstract void setController();
    public void update(){}
}
