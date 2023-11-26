package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.view.View;

public abstract class ElementView extends View<CourtModel> {
    public ElementView(CourtModel ElementModel){
        super(ElementModel);
    }
    public abstract void draw(GUI gui);
}
