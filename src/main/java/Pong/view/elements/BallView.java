package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;

import java.io.IOException;

public class BallView implements ElementView<BallModel>{
    public BallView() {

    }
    public void draw(BallModel model, GUI gui){
        gui.drawBall(model.getPosition());
    }
}
