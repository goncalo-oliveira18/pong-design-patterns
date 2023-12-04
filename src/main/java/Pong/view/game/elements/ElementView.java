package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.ElementModel;
import Pong.view.View;

public interface ElementView<T extends ElementModel> {
    public abstract void draw(T element, GUI gui);
}
