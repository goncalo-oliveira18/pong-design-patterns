package Pong.controller.elements;

import Pong.model.CourtModel;

public class PaddleController2 extends PaddleController {
        public PaddleController2(CourtModel model) {
            super(model);
        }

        @Override
        public void createPaddleModel() {
            paddleModel = model.getPaddle2();
        }

}
