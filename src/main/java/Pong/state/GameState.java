package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.CourtController;
import Pong.controller.PlayController;
import Pong.model.CourtModel;
import Pong.model.PlayModel;
import Pong.model.creator.factory.PlayFactory;
import Pong.view.CourtView;
import Pong.view.PlayView;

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
