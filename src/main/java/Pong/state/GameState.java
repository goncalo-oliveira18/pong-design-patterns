package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.game.PlayController;
import Pong.model.game.PlayModel;
import Pong.view.game.PlayView;

public class GameState extends State<PlayModel>{
    public GameState(PlayModel model, GUI gui) {
        super(model, gui);
    }
    @Override
    public void createController(PlayModel model) {
        controller = new PlayController(model, gui);
    }

    @Override
    public void createView(PlayModel model) {
        view = new PlayView(model);
    }

}
