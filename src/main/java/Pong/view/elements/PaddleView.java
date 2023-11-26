package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.PaddleModel;

import java.io.IOException;

public class PaddleView extends ElementView{
    public PaddleView(CourtModel paddleModel){
        super(paddleModel);
    }
    public void draw(GUI gui){
        gui.clear();
        for(PaddleModel paddle : model.getPaddles()) {
            gui.drawPaddle(paddle.getPosition(), paddle.getColor());
        }
        try {
            gui.refresh();
        } catch (IOException e) {

        }
    }
}
