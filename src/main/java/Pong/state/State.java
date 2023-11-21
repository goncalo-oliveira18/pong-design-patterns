package Pong.state;

import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State {
    private Model model;
    private View view;
    private Controller controller;
    public State(){}
    public Controller getController(){
        return controller;
    }
    public abstract void setView();
    public abstract void setModel();
    public void update(){}
}
