package Pong.model.elements.power;

import Pong.model.elements.PaddleModel;

public class InvertPower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        paddleModel.invert();
    }
}
