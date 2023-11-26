package Pong.GUI;

import Pong.model.Position;
import java.io.IOException;
public interface GUI {

    boolean getNextAction() throws IOException;
    void drawBall(Position position);
    void drawPadlle(Position position);
    void drawPowerbox(Position position);
    void drawText(Position position, String text, String color);
    void drawCourt();
    void drawMenu();
    void drawScoreBoard(Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;

    enum ACTION {UP1, DOWN1, UP2, DOWN2, SELECT}
}
