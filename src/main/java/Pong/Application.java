package Pong;

import Pong.GUI.LanternaGUI;
import Pong.GUI.LanternaTerminal;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {
    public static void main(String[] args) throws IOException, FontFormatException {
        Game game = new Game(new LanternaGUI(new LanternaTerminal(Game.DEFAULT_TERMINAL_SIZE.getColumns(), Game.DEFAULT_TERMINAL_SIZE.getRows(), Game.DEFAULT_FONT_SIZE).getScreen()));
        game.run();
    }
}
