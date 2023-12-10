package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.PaddleModel;
import com.googlecode.lanterna.TextColor;

import java.io.IOException;
import java.util.List;

public interface GUI {

    boolean getNextAction() throws IOException;
    void drawBall(Position position);
    void drawSpike(Position position);
    void drawPaddle(PaddleModel paddle);
    void drawPowerBox(Position position, TextColor color);
    void drawText(Position position, String text, String color);
    void drawCourt();

    void drawScoreBoard(int score1, int score2);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void addObserver(KeyObserver observer);
    public List<KeyObserver> getObservers();



}
