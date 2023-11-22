package Pong.view.elements;

import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.view.View;

public abstract class ElementView extends View<CourtModel> {
    public ElementView(CourtModel ElementModel){
        super(ElementModel);
    }
    public abstract void draw();
}
