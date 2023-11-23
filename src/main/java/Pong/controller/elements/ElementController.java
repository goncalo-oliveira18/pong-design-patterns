package Pong.controller.elements;

import Pong.Game;
import Pong.controller.Controller;
import Pong.model.CourtModel;
import Pong.model.Model;

public abstract class ElementController extends Controller<CourtModel> {
    public ElementController(CourtModel model){
        super(model);
    }
    @Override
    public abstract void execute(Game game);
    @Override
    protected abstract void setView();
    @Override
    protected abstract void processKey(Game game);

}
