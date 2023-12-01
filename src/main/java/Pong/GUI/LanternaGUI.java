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
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import Pong.model.Position;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class LanternaGUI implements GUI{
    final Screen screen;
    private List<KeyObserver> keyObservers;
    public LanternaGUI(Screen screen) {
        this.screen = screen;
        keyObservers = new ArrayList<>();
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException {
    AWTTerminalFontConfiguration fontConfig = loadFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
        keyObservers = new ArrayList<>();
    }
    protected Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }
    protected Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }
    private AWTTerminalFontConfiguration loadFont() throws FontFormatException, IOException {
       File fontFile = new File("src/main/resources/PongFont.ttf");
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 12);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        return fontConfig;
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

    //Temporary function! (Not efficient)
    public void addObserver(KeyObserver observer){
        for(KeyObserver observersInList: keyObservers){
            if(observersInList == observer){
                return;
            }
        }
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
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        /*
        for(int x = position.getX(); x < position.getX() + CourtModel.getPowerBoxWidth(); x++){
            graphics.setCharacter(new TerminalPosition(x, position.getY()), '-');
        }
        for(int x = position.getX(); x < position.getX() + CourtModel.getPowerBoxWidth(); x++){
            graphics.setCharacter(new TerminalPosition(x, position.getY() + CourtModel.getPowerBoxHeight() - 1), '-');
        }
        for(int y = position.getY(); y < position.getY() + CourtModel.getPowerBoxHeight(); y++){
            graphics.setCharacter(new TerminalPosition(position.getX(), y), '|');
        }
        for(int y = position.getY(); y < position.getY() + CourtModel.getPowerBoxHeight(); y++){
            graphics.setCharacter(new TerminalPosition(position.getX() + CourtModel.getPowerBoxWidth() - 1, y), '|');
        }
       // graphics.setCharacter(new TerminalPosition(position.getX(), position.getY()), 'P');
        graphics.enableModifiers(SGR.BOLD);
        */
        graphics.setCharacter(new TerminalPosition(30, 30), '{');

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
