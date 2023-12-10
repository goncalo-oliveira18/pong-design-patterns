package Pong;

import Pong.GUI.GUI;
import Pong.GUI.LanternaGUI;
import Pong.GUI.LanternaTerminal;
import Pong.model.menu.MainMenuModel;
import Pong.state.menu.MenuState;
import Pong.state.State;
import com.googlecode.lanterna.TerminalSize;

import java.awt.*;
import java.io.IOException;
import java.util.logging.Logger;

import static java.util.logging.Level.INFO;

public class Game {
    public static Logger logger = Logger.getLogger(Game.class.getName());
    State state;
    GUI gui;
    public static final TerminalSize DEFAULT_TERMINAL_SIZE = new TerminalSize(30, 18);
    public static final int DEFAULT_FONT_SIZE = 40;
    int endingResult;
    public void setEndingResult(int endingResult){
        this.endingResult = endingResult;
    }
    public int getEndingResult(){return endingResult;}
    public Game(GUI gui) throws IOException, FontFormatException {
       // changeTerminalProperty(DEFAULT_TERMINAL_SIZE, DEFAULT_FONT_SIZE);
        this.gui = gui;
        setState(new MenuState(new MainMenuModel(this), gui));
    }

    public void setState(State state) {
        this.state = state;
    }
    public void changeTerminalProperty(TerminalSize size, int fontSize) throws IOException, FontFormatException {
        changeGui(new LanternaGUI(new LanternaTerminal(size.getColumns(), size.getRows(), fontSize).getScreen()));
    }
    public void changeTerminalProperty() throws IOException, FontFormatException {
        changeGui(new LanternaGUI(new LanternaTerminal().getScreen()));
    }
    void changeGui (GUI newGUI) throws IOException {
        if (gui != null) {
            gui.close();
        }
        this.gui = newGUI;
    }
    public void run() throws IOException {
        int FPS = 50;
        int frameTime = 1000 / FPS;

        boolean running = true;
        while(running && this.state!=null){
            gui.clear();
            long startTime = System.currentTimeMillis();
            running = gui.getNextAction();
            state.update(this, gui);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;
            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                logger.log(INFO, "something has gone terribly wrong", e);
            }
            gui.refresh();
        }
        gui.close();
    }

    public GUI getGUI(){return gui;}
}
