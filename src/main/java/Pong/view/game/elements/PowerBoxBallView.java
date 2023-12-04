package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.power.PowerBoxBallModel;

public class PowerBoxBallView implements ElementView<PowerBoxBallModel>{
    public PowerBoxBallView(){}
    @Override
    public void draw(PowerBoxBallModel model, GUI gui) {
        gui.drawPowerbox(model.getPosition(), model.getColor());
    }
}
