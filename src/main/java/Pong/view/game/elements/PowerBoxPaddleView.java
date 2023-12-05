package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

public class PowerBoxPaddleView implements ElementView<PowerBoxPaddleModel>{
    public PowerBoxPaddleView(){}

    @Override
    public void draw(PowerBoxPaddleModel model, GUI gui) {
        gui.drawPowerbox(model.getPosition(), model.getColor());
    }
}
