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

    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;
        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.ArrowUp) return ACTION.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return ACTION.DOWN;
        if (keyStroke.getKeyType() == KeyType.Character) return ACTION.UP; //needs to check which character is
        if (keyStroke.getKeyType() == KeyType.Character) return ACTION.DOWN; //needs to check which character is
        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        return ACTION.NONE;
    }

    public void notifyObservers(){}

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
