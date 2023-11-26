package Pong;

import Pong.GUI.GUI;
import Pong.model.MenuModel;
import Pong.state.MenuState;
import Pong.state.State;

public class Game {
    private State state;

    private GUI gui;
    public Game(){
        this.state = new MenuState(new MenuModel());
    }
    public void setState(State state){}
    public void run(){
        while(this.state != null){
            state.update(this, gui);
            break;
        }
    }
}
