package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;

import java.io.IOException;

public class BallView extends ElementView{
    public BallView(CourtModel BallModel) {
        super(BallModel);
    }
    public void draw(GUI gui){
        for(BallModel ball : model.getBalls()) {
            gui.drawBall(ball.getPosition());
        }

    }
}
