package Pong.model.elements.power;

import Pong.model.elements.PaddleModel;

public class EnlargePower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        paddleModel.setHeight(paddleModel.getHeight() + 3);
    }
}
