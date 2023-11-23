package Pong.controller.elements;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.view.elements.PaddleView;



public class PaddleController1 extends PaddleController {
    public PaddleController1(CourtModel model) {
        super(model);
    }

    @Override
    public void createPaddleModel() {
        paddleModel = model.getPaddle1();
    }
}


