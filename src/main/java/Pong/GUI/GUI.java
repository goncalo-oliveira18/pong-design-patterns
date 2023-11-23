package Pong.GUI;

import Pong.model.Position;
import java.io.IOException;
public interface GUI {

    void drawball(Position position);
    void drawPadlle(Position position);
    void drawPowerbox(Position position);
    void drawText(Position position, String text, String color);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
}
