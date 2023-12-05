package Pong.model.game.elements.power;

import Pong.model.game.elements.PaddleModel;

public class InvertPower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        paddleModel.invert();
    }
}
