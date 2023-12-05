package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.ElementModel;

public interface ElementView<T extends ElementModel> {
    public abstract void draw(T element, GUI gui);
}
