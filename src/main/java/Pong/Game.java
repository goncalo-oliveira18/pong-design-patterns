package Pong;

import Pong.state.MenuState;
import Pong.state.State;

public class Game {
    private State state;
    public Game(){
        this.state = new MenuState();
    }
    public void setState(State state){}
    public void run(){
    }
}
