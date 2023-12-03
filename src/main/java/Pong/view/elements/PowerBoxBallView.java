package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.elements.PowerBoxBallModel;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerBoxPaddleModel;

public class PowerBoxBallView implements ElementView<PowerBoxBallModel>{
    public PowerBoxBallView(){}
    @Override
    public void draw(PowerBoxBallModel model, GUI gui) {
        gui.drawPowerbox(model.getPosition(), model.getColor());
    }
}
