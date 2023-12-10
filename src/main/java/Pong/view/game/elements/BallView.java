package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.BallModel;

public class BallView implements ElementView<BallModel>{
    public BallView() {

    }
    @Override
    public void draw(BallModel model, GUI gui){
        gui.drawBall(model.getPosition());
    }
}
