package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;

import java.io.IOException;

public class PaddleView implements ElementView<PaddleModel>{
    public PaddleView() {

    }
    public void draw(PaddleModel model, GUI gui){
        gui.drawPaddle(model.getPosition(), model.getColor());
    }
}
