package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.CourtModel;

public abstract class ElementController extends Controller<CourtModel> {
    public ElementController(CourtModel model, GUI gui){
        super(model, gui);
    }
    @Override
    public abstract void execute(Game game);

}
