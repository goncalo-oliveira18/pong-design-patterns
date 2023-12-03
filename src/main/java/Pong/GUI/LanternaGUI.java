package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import Pong.model.Position;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LanternaGUI implements GUI{
    final Screen screen;
    private List<KeyObserver> keyObservers;
    public LanternaGUI(Screen screen) {
        this.screen = screen;
        keyObservers = new ArrayList<>();
    }

    public boolean getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return true;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q' || keyStroke.getKeyType() == KeyType.EOF){
            return false;
        }
       notifyObservers(keyStroke);
        return true;
    }

    public void notifyObservers(KeyStroke keyStroke){
        for (KeyObserver keyObserver:keyObservers){
            keyObserver.keyPressed(keyStroke);
        }
    }

    public void addObserver(KeyObserver observer){
        keyObservers.add(observer);
    }
    @Override
    public void drawBall(Position position) {
        TextGraphics graphics = screen.newTextGraphics();

        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));

       graphics.setCharacter(new TerminalPosition(position.getX(), position.getY()), '`');
        graphics.enableModifiers(SGR.BOLD);

    }

    @Override
    public void drawPaddle(Position position, TextColor color) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(color);
        TerminalPosition topLeftCorner = new TerminalPosition(position.getX(), position.getY());
        TerminalSize paddleSize = new TerminalSize(CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight());
        graphics.fillRectangle(topLeftCorner, paddleSize, ' ');

    }

    @Override
    public void drawPowerbox(Position position) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString("#CCCC00"));
        graphics.setCharacter(new TerminalPosition(position.getX(), position.getY()), '{');
        graphics.setCharacter(new TerminalPosition(position.getX() + 1, position.getY()), '-');
        graphics.setCharacter(new TerminalPosition(position.getX() + 2, position.getY()), '}');
        graphics.setCharacter(new TerminalPosition(position.getX(), position.getY() + 1), '@');
        graphics.setCharacter(new TerminalPosition(position.getX(), position.getY() + 2), '[');
        graphics.setCharacter(new TerminalPosition(position.getX() + 1, position.getY() + 2), '_');
        graphics.setCharacter(new TerminalPosition(position.getX() + 2, position.getY() + 1), '^');
        graphics.setCharacter(new TerminalPosition(position.getX() + 2, position.getY() + 2), ']');
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.setCharacter(new TerminalPosition(position.getX() + 1, position.getY() + 1), '?');

    }


    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics g = screen.newTextGraphics();
        g.setForegroundColor(TextColor.Factory.fromString(color));
        g.putString(position.getX(), position.getY(), text);

    }

    @Override
    public void drawCourt() {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        for(int y = 0; y < CourtModel.getCourtHeight(); y++){
            graphics.setCharacter(new TerminalPosition(CourtModel.getCourtWidth()/ 2, y), '|');
        }
    }



    @Override
    public void drawScoreBoard(int score1, int score2) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.putString((CourtModel.getCourtWidth()/2)-7,2,String.valueOf(score1/10)+String.valueOf(score1%10));
        graphics.putString((CourtModel.getCourtWidth()/2)+5,2,String.valueOf(score2/10)+String.valueOf(score2%10));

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
