package Pong;

import Pong.GUI.GUI;
import Pong.GUI.LanternaGUI;
import Pong.model.MenuModel;
import Pong.model.creator.factory.InitialFactory;
import Pong.state.GameState;
import Pong.state.MenuState;
import Pong.state.State;
import Pong.model.CourtModel;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private State state;
    private GUI gui;
    public Game() throws IOException, FontFormatException {
       // this.state = new MenuState(new MenuModel());
        this.gui = new LanternaGUI(110, 68);
        this.state = new GameState(new InitialFactory().createCourt());
    }
    public void setState(State state){}
   // public GUI getGUI(){return gui;}
    public void run() throws IOException {
        int FPS = 40;
        int frameTime = 1000 / FPS;

        boolean running = true;
        while(running){
            gui.clear();
            long startTime = System.currentTimeMillis();
            running = gui.getNextAction();
            state.update(this, gui);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;
            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
            gui.refresh();
        }
        gui.close();
    }
}
