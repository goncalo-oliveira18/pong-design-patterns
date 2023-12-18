package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import Pong.model.game.elements.Position;
import Pong.GUI.GUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LanternaGUI implements GUI{
    private final Screen screen;
    List<KeyObserver> keyObservers;
    public LanternaGUI(Screen screen) {
        this.screen = screen;
        keyObservers = new ArrayList<>();
    }
    @Override

    public boolean getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return true;
        if ((keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') || keyStroke.getKeyType() == KeyType.EOF){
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
    @Override
    public void addObserver(KeyObserver observer){
        keyObservers.add(observer);
    }
    @Override
    public List<KeyObserver> getObservers(){
        return keyObservers;
    }


    @Override
    public void drawBall(Position position) {
        TextGraphics graphics = screen.newTextGraphics();

        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));

       graphics.setCharacter(new TerminalPosition(position.getX(), position.getY()), '`');
        graphics.enableModifiers(SGR.BOLD);

    }

    @Override
    public void drawSpike(Position position) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));

        graphics.setCharacter(new TerminalPosition(position.getX(), position.getY()), '#');
        graphics.setCharacter(new TerminalPosition(position.getX(), position.getY() - 1), '%');
        graphics.setCharacter(new TerminalPosition(position.getX() + 1, position.getY()), '&');
        graphics.setCharacter(new TerminalPosition(position.getX() + 1, position.getY() - 1), '<');

        graphics.enableModifiers(SGR.BOLD);

    }

    @Override
    public void drawPaddle(PaddleModel paddle) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(paddle.getColor());
        graphics.setForegroundColor(TextColor.ANSI.BLACK);
        TerminalPosition topLeftCorner = new TerminalPosition(paddle.getPosition().getX(), paddle.getPosition().getY());
        TerminalSize paddleSize = new TerminalSize(paddle.getWidth(), paddle.getHeight());
        graphics.fillRectangle(topLeftCorner, paddleSize, ' ');
        if(paddle.getInversion()){
            graphics.fillRectangle(topLeftCorner, paddleSize, '!');
        }

    }

    @Override
    public void drawPowerBox(Position position, TextColor color) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(color);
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
        graphics.putString((CourtModel.getCourtWidth()/2)-7,2, score1 / 10 +String.valueOf(score1%10));
        graphics.putString((CourtModel.getCourtWidth()/2)+5,2, score2 / 10 +String.valueOf(score2%10));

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
