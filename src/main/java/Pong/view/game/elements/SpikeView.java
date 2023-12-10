package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.ElementModel;
import Pong.model.game.elements.SpikeModel;

public class SpikeView implements ElementView<SpikeModel> {

    @Override
    public void draw(SpikeModel element, GUI gui) {
        gui.drawSpike(element.getPosition());
    }
}
