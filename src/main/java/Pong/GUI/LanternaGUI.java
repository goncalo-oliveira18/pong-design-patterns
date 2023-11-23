package Pong.GUI;

import com.googlecode.lanterna.screen.Screen;

import Pong.model.Position;
import java.io.IOException;

public class LanternaGUI implements GUI{
    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    @Override
    public void drawball(Position position) {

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
