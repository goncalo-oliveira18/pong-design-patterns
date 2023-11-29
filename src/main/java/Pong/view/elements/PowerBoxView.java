package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PowerBoxModel;

public class PowerBoxView implements ElementView<PowerBoxModel>{
    public PowerBoxView() {
    }
    public void draw(PowerBoxModel model, GUI gui){
        gui.drawPowerbox(model.getPosition());
    }
}
