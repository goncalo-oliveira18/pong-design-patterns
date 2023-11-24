package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.view.elements.PowerBoxView;

public class PowerBoxController extends ElementController{

    public PowerBoxController(CourtModel model, GUI gui) {
        super(model, gui);
    }


    @Override
    protected void setView(GUI gui) {
        view = new PowerBoxView(getModel(), gui);
    }

    @Override
    public void execute(Game game) {

    }
}
