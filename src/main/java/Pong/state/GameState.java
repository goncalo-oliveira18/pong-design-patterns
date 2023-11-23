package Pong.state;

import Pong.Command;
import Pong.GUI.GUI;
import Pong.controller.CourtController;
import Pong.controller.MenuController;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;

public class GameState extends State<CourtModel>{
    public GameState(GUI gui) {
        super(gui);
    }
    @Override
    public CourtModel createModel() {
        return new CourtModel();
    }
    @Override
    public void createController(CourtModel model, GUI gui) {
        controller = new CourtController(model, gui);
    }
    @Override
    public Command getCommand() {
        return null;
    }
}
