package Pong;

import Pong.state.MenuState;
import Pong.state.State;

public class Game {
    private State state;
    private int width;
    private int height;
    public Game(int width, int height){
        this.width = width;
        this.height = height;
        this.state = new MenuState();
    }
    public void setState(State state){}
    public void run(){
    }
}
