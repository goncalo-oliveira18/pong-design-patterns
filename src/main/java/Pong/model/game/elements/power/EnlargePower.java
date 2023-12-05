package Pong.model.game.elements.power;

import Pong.model.game.elements.PaddleModel;

public class EnlargePower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        paddleModel.setHeight(paddleModel.getHeight() + 3);
    }
}
