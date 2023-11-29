package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.CourtController;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class GameState extends State<CourtModel>{
    public GameState(CourtModel model) {
        super(model);
    }
    @Override
    public void createController(CourtModel model) {
        controller = new CourtController(model);
    }

    @Override
    public void createView(CourtModel model) {
        view = new CourtView(model);
    }

}
