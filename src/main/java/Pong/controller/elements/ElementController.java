package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.CourtModel;

public abstract class ElementController extends Controller<CourtModel> {
    public ElementController(CourtModel model){
        super(model);
    }
    @Override
    public abstract void execute(Game game, GUI gui);
    @Override
    protected abstract void setView();

}
