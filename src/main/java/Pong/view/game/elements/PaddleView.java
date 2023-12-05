package Pong.view.game.elements;

import Pong.GUI.GUI;
import Pong.model.game.elements.PaddleModel;

public class PaddleView implements ElementView<PaddleModel>{
    public PaddleView() {

    }
    public void draw(PaddleModel model, GUI gui){
        gui.drawPaddle(model);
    }
}
