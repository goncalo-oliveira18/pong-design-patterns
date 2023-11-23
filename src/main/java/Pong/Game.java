package Pong;

import Pong.GUI.GUI;
import Pong.state.MenuState;
import Pong.state.State;

public class Game {
    private State state;
    private int width;
    private int height;
    private GUI gui;
    public Game(int width, int height){
        this.width = width;
        this.height = height;
        this.state = new MenuState(gui);
    }
    public void setState(State state){}
    public void run(){
        while(this.state != null){
            state.update(this);
            break;
        }
    }
}
