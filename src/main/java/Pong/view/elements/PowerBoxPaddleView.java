package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerBoxPaddleModel;

public class PowerBoxPaddleView implements ElementView<PowerBoxPaddleModel>{
    public PowerBoxPaddleView(){}

    @Override
    public void draw(PowerBoxPaddleModel model, GUI gui) {
        gui.drawPowerbox(model.getPosition(), model.getColor());
    }
}
