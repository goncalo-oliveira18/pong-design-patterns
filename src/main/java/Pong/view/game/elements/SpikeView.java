package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.ElementModel;

public class SpikeView implements ElementView {
    @Override
    public void draw(ElementModel element, GUI gui) {
        gui.drawSpike(element.getPosition());
    }
}
