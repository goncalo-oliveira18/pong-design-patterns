package Pong.model.game.elements.power;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;

public class EnlargePower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        if(paddleModel.getHeight() < CourtModel.getCourtHeight() - 9) {
            paddleModel.setHeight(paddleModel.getHeight() + 3);
        }
    }
}
