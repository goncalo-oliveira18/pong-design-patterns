package Pong.model.elements.power;

import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.BallModel;

public class TeleportPower implements PowerStrategy<BallModel> {
    public TeleportPower(){}
    @Override
    public void applyPower(BallModel ball) {
        MyRandom random = new MyRandom();
        int randomX = random.nextInt(15, CourtModel.getCourtWidth() - 15);
        int randomY = random.nextInt(7, CourtModel.getCourtHeight() - 7);
        ball.setPosition(new Position(randomX, randomY));

    }
}
