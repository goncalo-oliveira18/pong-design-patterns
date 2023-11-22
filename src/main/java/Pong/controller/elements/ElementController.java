package Pong.controller.elements;

import Pong.Game;
import Pong.controller.Controller;
import Pong.model.CourtModel;
import Pong.model.Model;

public abstract class ElementController extends Controller<CourtModel> {
    public ElementController(CourtModel courtModel){
        super(courtModel);
    }
    @Override
    public abstract void execute(Game game);

}
