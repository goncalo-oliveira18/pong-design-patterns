package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.CourtController;
import Pong.model.CourtModel;

public class GameState extends State<CourtModel>{
    public GameState(GUI gui, CourtModel model) {
        super(gui, model);
    }
    @Override
    public void createController(CourtModel model, GUI gui) {
        controller = new CourtController(model, gui);
    }

}
