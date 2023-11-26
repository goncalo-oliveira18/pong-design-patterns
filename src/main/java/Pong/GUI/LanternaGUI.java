package Pong.GUI;

import Pong.controller.KeyObserver;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import Pong.model.Position;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LanternaGUI implements GUI{
    private final Screen screen;
    private List<KeyObserver> keyObservers;
    public LanternaGUI(Screen screen) {
        this.screen = screen;
        keyObservers = new ArrayList<>();
    }

    public boolean getNextAction() throws IOException {
        ACTION action = null;
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke.getKeyType() == KeyType.Character){
            char character = keyStroke.getCharacter();
            if (character == 'q') {
                return false;
            }
        }
        else if (keyStroke.getKeyType() == KeyType.ArrowUp)  action= ACTION.UP2;
        else if (keyStroke.getKeyType() == KeyType.ArrowDown) action= ACTION.DOWN2;
        else if (keyStroke.getKeyType() == KeyType.Character){
            char character = keyStroke.getCharacter();
            if (character == 'w') {
                action= ACTION.UP1;
            }
        }
        else if (keyStroke.getKeyType() == KeyType.Character){
            char character = keyStroke.getCharacter();
            if (character == 's') {
                 action= ACTION.DOWN1;
            }
        }
        else if (keyStroke.getKeyType() == KeyType.Enter) action=ACTION.SELECT;
        else return false;
        notifyObservers(action);
        return true;
    }

    public void notifyObservers(ACTION action){
        for (KeyObserver keyObserver:keyObservers){
            keyObserver.keyPressed(action);
        }

    }

    @Override
    public void drawBall(Position position) {

    }

    @Override
    public void drawPadlle(Position position) {

    }

    @Override
    public void drawPowerbox(Position position) {

    }


    @Override
    public void drawText(Position position, String text, String color) {

    }

    @Override
    public void drawCourt() {

    }

    @Override
    public void drawMenu() {

    }

    @Override
    public void drawScoreBoard(Position position) {

    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }
}
