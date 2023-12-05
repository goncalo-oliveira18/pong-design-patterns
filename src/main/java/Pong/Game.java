package Pong;

import Pong.GUI.GUI;
import Pong.GUI.LanternaGUI;
import Pong.GUI.LanternaTerminal;
import Pong.model.MainMenuModel;
import Pong.state.MenuState;
import Pong.state.State;
import com.googlecode.lanterna.TerminalSize;

import java.awt.*;
import java.io.IOException;
import java.util.Stack;

public class Game {
    private State state;
   // private Stack<State> statesStack;
    private GUI gui;
    public static final TerminalSize DEFAULT_TERMINAL_SIZE = new TerminalSize(30, 18);
    public static final int DEFAULT_FONT_SIZE = 40;
    public static int ENDING_RESULT = 10;
    public Game() throws IOException, FontFormatException {
     //   statesStack = new Stack<>();
        changeTerminalProperty(DEFAULT_TERMINAL_SIZE, DEFAULT_FONT_SIZE);
        setState(new MenuState(new MainMenuModel(this), gui));
    }

    public void setState(State state) {
      //  statesStack.push(state);
        this.state = state;
    }
    /*
    public void popState(){
        if(statesStack.size() <= 1){
            state = null;
        }
        else {
            System.out.println(statesStack.size());
            statesStack.pop();
            state = statesStack.peek();
        System.out.println(statesStack.size());
        }
    }

     */
    public void changeTerminalProperty(TerminalSize size, int fontSize) throws IOException, FontFormatException {
        changeGui(new LanternaGUI(new LanternaTerminal(size.getColumns(), size.getRows(), fontSize).getScreen()));
    }
    public void changeTerminalProperty() throws IOException, FontFormatException {
        changeGui(new LanternaGUI(new LanternaTerminal().getScreen()));
    }
    private void changeGui (LanternaGUI newGUI) throws IOException {
        if (gui != null) {
            gui.close();
        }
        this.gui = newGUI;
    }
    public void run() throws IOException {
        int FPS = 40;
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
            }
            gui.refresh();
        }
        gui.close();
    }

    public GUI getGUI(){return gui;}
}
