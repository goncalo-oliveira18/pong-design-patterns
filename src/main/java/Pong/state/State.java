package Pong.state;

import Pong.Command;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.Model;
import Pong.view.View;

public abstract class State {
    //protected Gui gui
    protected Controller controller;
    public State(){ //vai receber Gui gui
        createController(createModel());
    }
    public abstract Model createModel();
    public abstract void createController(Model model);
    public void update(Game game){}
    public abstract Command getCommand();
}
