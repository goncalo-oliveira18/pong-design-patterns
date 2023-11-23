package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.view.View;

public abstract class ElementView extends View<CourtModel> {
    public ElementView(CourtModel ElementModel, GUI gui){
        super(ElementModel, gui);
    }
    public abstract void draw();
}
