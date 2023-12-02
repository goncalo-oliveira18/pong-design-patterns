package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.elements.PowerBoxBallModel;

public class PowerBoxView implements ElementView<PowerBoxBallModel>{
    public PowerBoxView() {
    }
    public void draw(PowerBoxBallModel model, GUI gui){
        gui.drawPowerbox(model.getPosition(), model.getColor());
    }
}
