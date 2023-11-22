package Pong;

import Pong.controller.CourtController;
import Pong.model.CourtModel;
import Pong.state.State;
import Pong.view.CourtView;

public class PongGame {
    public static void main(String[] args) {
        Game game = new Game(170, 50);
        game.run();
    }
}
