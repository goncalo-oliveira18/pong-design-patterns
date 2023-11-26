package Pong;

import Pong.GUI.GUI;
import Pong.GUI.LanternaGUI;
import Pong.model.MenuModel;
import Pong.state.GameState;
import Pong.state.MenuState;
import Pong.state.State;
import Pong.model.CourtModel;

import java.io.IOException;

public class Game {
    private State state;
    private GUI gui;
    public Game() throws IOException {
       // this.state = new MenuState(new MenuModel());
        this.gui = new LanternaGUI(170, 50);
        this.state = new GameState(new CourtModel());
    }
    public void setState(State state){}
    public void run() throws IOException {
        boolean running = true;
        while(running){
            running = gui.getNextAction();
            state.update(this, gui);
            gui.refresh();
        }
        gui.close();
    }
}
